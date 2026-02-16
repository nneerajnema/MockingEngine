package com.neeraj.mock.sample;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {
    private String name;
    private BigDecimal phoneNumber;
    private Timestamp createdAt;
    private boolean hasDrivingLicense;
}
