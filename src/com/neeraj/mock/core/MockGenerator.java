package com.neeraj.mock.core;

import org.springframework.stereotype.Component;

@Component
public class MockGenerator {

    public Object generateMock(String className) {
        // Logic to generate a mock instance of the given class
        // This is a placeholder implementation and should be replaced with actual logic
        Object mockInstance;
        try {
            Class<?> candidateClass = Class.forName(className);
            // Get the default constructor and create an instance
            mockInstance = candidateClass.getDeclaredConstructor().newInstance();
            // Populate fields with mock values
            for (var field : candidateClass.getDeclaredFields()) {
                field.setAccessible(true);
                Object mockValue = generateMockValue(field.getType());
                field.set(mockInstance, mockValue);
            }
        } catch (Exception e) {
            // Handle exceptions and return null if instantiation fails
            e.printStackTrace();
            return null;
        }
        return mockInstance;
    }

    private Object generateMockValue(Class<?> fieldType) {
        for (MockType mockType : MockType.values()) {
            if (mockType.supports(fieldType)) {
                return mockType.getMockValue();
            }
        }
        return null;
    }
}
