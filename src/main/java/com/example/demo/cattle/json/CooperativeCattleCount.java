package com.example.demo.cattle.json;

import java.util.List;

public record CooperativeCattleCount(Integer coopId, long total, List<CattleCategory> categories) {
}
