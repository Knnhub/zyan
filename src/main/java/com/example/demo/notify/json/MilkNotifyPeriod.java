package com.example.demo.notify.json;

import java.time.LocalDate;

public record MilkNotifyPeriod(String period, LocalDate date, double quantity, long rowCount) {
}
