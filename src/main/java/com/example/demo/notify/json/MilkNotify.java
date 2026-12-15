package com.example.demo.notify.json;

import java.time.LocalDate;
import java.util.List;

public record MilkNotify(LocalDate date, List<MilkNotifyPeriod> periods) {
}
