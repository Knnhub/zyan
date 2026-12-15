package com.example.demo.missingMilk.json;

import java.time.LocalDate;
import java.util.List;

public record MissingMilkAlert(LocalDate date, int count, List<MissingCoop> cooperatives) {
}
