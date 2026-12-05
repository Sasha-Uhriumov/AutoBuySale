package com.sasha.autobuysale.service;

import com.sasha.autobuysale.dto.CarSearchDTO;
import com.sasha.autobuysale.dto.CreateCarDTO;
import com.sasha.autobuysale.dto.ResponseCarDTO;
import com.sasha.autobuysale.dto.UpdateCarDTO;
import com.sasha.autobuysale.entity.Car;
import com.sasha.autobuysale.enums.ClearedCustoms;
import com.sasha.autobuysale.exception.CarExists;
import com.sasha.autobuysale.exception.CarNotFound;
import com.sasha.autobuysale.mapper.CarMapper;
import com.sasha.autobuysale.repository.CarRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

import java.time.Year;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CarServiceTest {

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private CarService carService;

    @Test
    void createCar() {

        Long id = 1L;
        String brand = "BMW";
        String model = "M4";
        int year = 2014;
        int mileage = 20000;
        String generation = "F80";
        String bodyType = "Coupe";
        String vin = "rer3e39f9r4kr455efdef";

        CreateCarDTO createCarDTO = new CreateCarDTO();

        createCarDTO.setBrand(brand);
        createCarDTO.setModel(model);
        createCarDTO.setYear(Year.of(year));
        createCarDTO.setMileage(mileage);
        createCarDTO.setGeneration(generation);
        createCarDTO.setBodyType(bodyType);
        createCarDTO.setVin(vin);
        createCarDTO.setClearedCustoms(ClearedCustoms.YES);

        Car car = CarMapper.toEntity(createCarDTO);
        car.setId(id);

        when(carRepository.existsByVin(vin)).thenReturn(false);
        when(carRepository.save(any(Car.class))).thenReturn(car);

        ResponseCarDTO responseCarDTO = carService.createCar(createCarDTO);
        verify(carRepository, times(1)).save(any(Car.class));

        Assertions.assertNotNull(responseCarDTO);
        Assertions.assertEquals(id, responseCarDTO.getId());
        Assertions.assertEquals(brand, responseCarDTO.getBrand());
        Assertions.assertEquals(model, responseCarDTO.getModel());
        Assertions.assertEquals(Year.of(year), responseCarDTO.getYear());
        Assertions.assertEquals(mileage, responseCarDTO.getMileage());
        Assertions.assertEquals(generation, responseCarDTO.getGeneration());
        Assertions.assertEquals(bodyType, responseCarDTO.getBodyType());
        Assertions.assertEquals(vin, responseCarDTO.getVin());
        Assertions.assertEquals(ClearedCustoms.YES, responseCarDTO.getClearedCustoms());
    }
    @Test
    void createCar_shouldThrowCarExists_whenVinAlreadyExists() {

        CreateCarDTO createCarDTO = new CreateCarDTO();
        createCarDTO.setVin("vin1234");

        when(carRepository.existsByVin("vin1234")).thenReturn(true);

        Assertions.assertThrows(
                CarExists.class,
                () -> carService.createCar(createCarDTO)
        );

        verify(carRepository).existsByVin("vin1234");
        verify(carRepository, never()).save(any(Car.class));
    }

    @Test
    void searchCars_shouldReturnListOfCars() {

        CarSearchDTO carSearchDTO = new CarSearchDTO();

        Car car1 = new Car();
        car1.setClearedCustoms(true);
        Car car2 = new Car();
        car2.setClearedCustoms(true);

        when(carRepository.findAll(any(Specification.class))).thenReturn(List.of(car1, car2));

        List<ResponseCarDTO> result = carService.searchCars(carSearchDTO);

        Assertions.assertEquals(2, result.size());

        verify(carRepository).findAll(any(Specification.class));
    }

    @Test
    void searchCars_shouldReturnEmptyList_whenCarNotFound() {

        CarSearchDTO carSearchDTO = new CarSearchDTO();

        when(carRepository.findAll(any(Specification.class))).thenReturn(List.of());

        List<ResponseCarDTO> result = carService.searchCars(carSearchDTO);

        Assertions.assertTrue(result.isEmpty());

        verify(carRepository).findAll(any(Specification.class));
    }

    @Test
    void updateCar_shouldReturnUpdatedCar() {

        String vin = "rer3e39f9r4kr455efdef";

        Car existsCar = new Car();
        existsCar.setBrand("BMW");
        existsCar.setModel("M4");
        existsCar.setYear(Year.of(2014));
        existsCar.setMileage(20000);
        existsCar.setGeneration("F82");
        existsCar.setBodyType("Coupe");
        existsCar.setVin(vin);
        existsCar.setClearedCustoms(true);

        UpdateCarDTO carToUpdate = new UpdateCarDTO();
        carToUpdate.setBrand("BMW");
        carToUpdate.setModel("M4");
        carToUpdate.setYear(Year.of(2014));
        carToUpdate.setMileage(40000);
        carToUpdate.setGeneration("F82");
        carToUpdate.setBodyType("Coupe");
        carToUpdate.setClearedCustoms(ClearedCustoms.YES);

        ResponseCarDTO carAfterUpdate = new ResponseCarDTO();
        carAfterUpdate.setBrand("BMW");
        carAfterUpdate.setModel("M4");
        carAfterUpdate.setYear(Year.of(2014));
        carAfterUpdate.setMileage(40000);
        carAfterUpdate.setGeneration("F82");
        carAfterUpdate.setBodyType("Coupe");
        carAfterUpdate.setClearedCustoms(ClearedCustoms.YES);

        when(carRepository.findByVin(vin)).thenReturn(Optional.of(existsCar));
        when(carRepository.save(any(Car.class))).thenReturn(existsCar);

        ResponseCarDTO updatedCar = carService.updateCar(vin, carToUpdate);

        Assertions.assertEquals(vin, updatedCar.getVin());
        Assertions.assertEquals(carAfterUpdate.getBrand(), updatedCar.getBrand());
        Assertions.assertEquals(carAfterUpdate.getModel(), updatedCar.getModel());
        Assertions.assertEquals(carAfterUpdate.getYear(), updatedCar.getYear());
        Assertions.assertEquals(carAfterUpdate.getMileage(), updatedCar.getMileage());
        Assertions.assertEquals(carAfterUpdate.getGeneration(), updatedCar.getGeneration());
        Assertions.assertEquals(carAfterUpdate.getBodyType(), updatedCar.getBodyType());
        Assertions.assertEquals(carAfterUpdate.getClearedCustoms(), updatedCar.getClearedCustoms());

        verify(carRepository).save(any(Car.class));
        verify(carRepository).findByVin(vin);
    }

    @Test
    void updateCar_shouldThrowCarNotFound_WhenCarNotExists() {
        String vin = "rer3e39f9r4kr455efdef";
        UpdateCarDTO updateCarDTO = new UpdateCarDTO();

        when(carRepository.findByVin(vin)).thenReturn(Optional.empty());

        Assertions.assertThrows(
                CarNotFound.class,
                () -> carService.updateCar(vin, updateCarDTO)
        );

        verify(carRepository, times(1)).findByVin(vin);
    }

    @Test
    void deleteCarByVin_shouldDeleteCarWhenExists() {

        Car car = new Car();
        String vin = "rer3e39f9r4kr455efdef";

        when(carRepository.findByVin(vin)).thenReturn(Optional.of(car));

        carService.deleteCarByVin(vin);

        verify(carRepository, times(1)).findByVin(vin);
        verify(carRepository, times(1)).delete(car);
    }
}