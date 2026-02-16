package com.neeraj.mock;

import com.neeraj.mock.core.MockGenerator;
import com.neeraj.mock.sample.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MockingApplication implements CommandLineRunner {

    private final MockGenerator mockGenerator;

    @Autowired
    public MockingApplication(MockGenerator mockGenerator) {
        this.mockGenerator = mockGenerator;
    }

    public static void main(String[] args) {
        SpringApplication.run(MockingApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Object mockPerson = mockGenerator.generateMock(Person.class.getName());
        System.out.println("Mock Person Instance: " + mockPerson);
    }
}