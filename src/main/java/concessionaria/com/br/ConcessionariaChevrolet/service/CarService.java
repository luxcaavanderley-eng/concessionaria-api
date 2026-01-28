package concessionaria.com.br.ConcessionariaChevrolet.service;

import concessionaria.com.br.ConcessionariaChevrolet.model.Car;
import concessionaria.com.br.ConcessionariaChevrolet.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {
    @Autowired
    private CarRepository carRepository;

    public Car saveCar(Car car){
        return carRepository.save(car);
    }
    public List<Car> getAllCars(){
        return carRepository.findAll();
    }
    public Optional<Car> getCarById(Long id) {
        return carRepository.findById(id);
    }
    public Car updateCar(Long id, Car carDetails) {
        return carRepository.findById(id)
                .map(car -> {
                    car.setBrand(carDetails.getBrand());
                    car.setModel(carDetails.getModel());
                    car.setYear(carDetails.getYear());
                    car.setPrice(carDetails.getPrice());
                    return carRepository.save(car);
                })
                .orElseGet(() -> {
                    return null;
                });


    }
    public boolean deleteCar(Long id) {
        if (carRepository.existsById(id)) {
            carRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
