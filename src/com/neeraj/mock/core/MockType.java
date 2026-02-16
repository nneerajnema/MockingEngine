package com.neeraj.mock.core;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public enum MockType {
    STRING {
        @Override
        public boolean supports(Class<?> fieldType) {
            return fieldType.equals(String.class);
        }

        @Override
        public Object getMockValue() {
            return getRandomInstance().ints(97, 122) // ASCII range for lowercase letters
                    .limit(10) // Generate a string of length 10
                    .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                    .toString();
        }
    },
    INTEGER {
        @Override
        public boolean supports(Class<?> fieldType) {
            return fieldType.equals(int.class) || fieldType.equals(Integer.class);
        }

        @Override
        public Object getMockValue() {
            return getRandomInstance().nextInt();
        }
    },
    BOOLEAN {
        @Override
        public boolean supports(Class<?> fieldType) {
            return fieldType.equals(boolean.class) || fieldType.equals(Boolean.class);
        }

        @Override
        public Object getMockValue() {
            return getRandomInstance().nextBoolean();
        }
    },
    BIGDECIMAL {
        @Override
        public boolean supports(Class<?> fieldType) {
            return fieldType.equals(java.math.BigDecimal.class);
        }

        @Override
        public Object getMockValue() {
            return new java.math.BigDecimal("123.45");
        }
    },
    TIMESTAMP {
        @Override
        public boolean supports(Class<?> fieldType) {
            return fieldType.equals(java.sql.Timestamp.class);
        }

        @Override
        public Object getMockValue() {
            return new java.sql.Timestamp(ThreadLocalRandom.current().nextInt() * 1000L);
        }
    };

    private static Random getRandomInstance() {
        return RandomInstanceHolder.randomInstance;
    }

    public abstract boolean supports(Class<?> fieldType);

    public abstract Object getMockValue();

    private static final class RandomInstanceHolder {
        private static final Random randomInstance = new Random();
    }
}
