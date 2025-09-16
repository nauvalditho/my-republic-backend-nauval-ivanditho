package com.myrepublic.backend.trial;

import com.myrepublic.backend.trial.testcase1.TestCase1;
import com.myrepublic.backend.trial.testcase1.model.Car;
import com.myrepublic.backend.trial.testcase2.TestCase2;
import com.myrepublic.backend.trial.testcase4.TestCase4;
import com.myrepublic.backend.trial.testcase5.TestCase5;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class MyRepublicApplication {
	public static void main(String[] args) {
		//Test Case 1
		System.out.println("Answer for Test Case 1");
		TestCase1 testCase1 = new TestCase1();
		List<Car> cars = testCase1.getListOfCars();
		for (Car car : cars) {
			System.out.println(car);
		}
		System.out.println();

		//Test Case 2
		System.out.println("Answer for Test Case 2");
		TestCase2 testCase2 = new TestCase2();
		String[] source = {
				"21090022002346,FCD5D9D34A6F",
				"21090022002838,FCD5D9D34C5B",
				"21090022002965,FCD5D9D34CDA",
				"21090022003748,FCD5D9D34FE9",
				"21090022003798,FCD5D9D3501B"
		};

		for (String line : source) {
			System.out.println(testCase2.formatMacAddress(line));
		}
		System.out.println();


		//Test Case 4
		System.out.println("Answer for Test Case 4");
		TestCase4 test = new TestCase4();
		int numberOfTerms = 10;

		System.out.println("a. " + test.arithmeticSequence(numberOfTerms));
		System.out.println("b. " + test.modifiedFibonacci(numberOfTerms));
		System.out.println("c. " + test.squareNumbers(numberOfTerms));
		System.out.println();

		//Test Case 5
		System.out.println("Answer for Test Case 5");
		TestCase5 testCase5 = new TestCase5();
		System.out.println(testCase5.generateAlphabetTriangle(5));
		System.out.println(testCase5.generateNumberTriangle(7));
		System.out.println();

		SpringApplication.run(MyRepublicApplication.class, args);
	}
}
