package com.example.car.controllers;

import com.example.car.entities.Car;
import com.example.car.repositories.CarRepository;
import com.example.car.services.ClientApi;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {
    private final CarRepository repo;
    private final ClientApi clientApi;

    public CarController(CarRepository repo, ClientApi clientApi) {
        this.repo = repo;
        this.clientApi = clientApi;
    }

    @PostMapping
    public Car save(@RequestBody Car car) {
        return repo.save(car);
    }

    @GetMapping
    public List<Car> findAll() {
        List<Car> cars = repo.findAll();
        for (Car c : cars) {
            if (c.getClientId() != null) {
                try {
                    c.setClient(clientApi.findClientById(c.getClientId()));
                } catch (Exception ignored) {
                }
            }
        }
        return cars;
    }

    @GetMapping("/byClient/{clientId}")
    public List<Car> findByClient(@PathVariable Long clientId) {
        List<Car> cars = repo.findByClientId(clientId);
        for (Car c : cars) {
            try {
                c.setClient(clientApi.findClientById(clientId));
            } catch (Exception ignored) {
            }
        }
        return cars;
    }
}
