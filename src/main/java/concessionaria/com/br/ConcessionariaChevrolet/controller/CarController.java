package concessionaria.com.br.ConcessionariaChevrolet.controller;

import concessionaria.com.br.ConcessionariaChevrolet.model.Car;
import concessionaria.com.br.ConcessionariaChevrolet.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cars")
public class CarController {
    @Autowired
    private CarService carService;

    @PostMapping
    public ResponseEntity<Car> createCar(@RequestBody Car car) {
        Car savedCar = carService.saveCar(car);
        return new ResponseEntity<>(savedCar, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Car>> getAllCars() {
        List<Car> cars = carService.getAllCars();
        return new ResponseEntity<>(cars, HttpStatus.OK); // Retorna 200 OK
    }
    @GetMapping("/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable Long id) {
        Optional<Car> car = carService.getCarById(id);
        return car.map(value -> new ResponseEntity<>(value, HttpStatus.OK)) // Retorna 200 OK
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND)); // Retorna 404 Not Found
    }

    @PutMapping("/{id}")
    public ResponseEntity<Car> updateCar(@PathVariable Long id, @RequestBody Car carDetails) {
        Car updatedCar = carService.updateCar(id, carDetails);
        if (updatedCar != null) {
            return new ResponseEntity<>(updatedCar, HttpStatus.OK); // Retorna 200 OK
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Retorna 404 Not Found
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteCar(@PathVariable Long id) {
        if (carService.deleteCar(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Retorna 204 No Content
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Retorna 404 Not Found
    }

}
