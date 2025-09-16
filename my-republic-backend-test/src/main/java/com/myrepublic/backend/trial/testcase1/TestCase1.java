package com.myrepublic.backend.trial.testcase1;

import com.myrepublic.backend.trial.testcase1.model.Car;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@ToString
public class TestCase1 {
    public List<Car> getListOfCars() {
        List<Car> listOfCars = new ArrayList<>();
        listOfCars.add(new Car("Red", "120", "300", "Toyota"));
        listOfCars.add(new Car("Blue", "130", "350", "Honda"));
        listOfCars.add(new Car("Grey", "110", "250", "Suzuki"));
        return listOfCars;
    }
}
