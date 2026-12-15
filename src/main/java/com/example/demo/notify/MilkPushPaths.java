package com.example.demo.notify;

import java.nio.file.Path;

/**
 * Firebase credentials: set FIREBASE_SERVICE_ACCOUNT to the service-account JSON path.
 * When the variable is unset, the path is secret/firebase-service-account.json from the
 * process working directory. Jobs are stored in MILK_PUSH_JOBS, or secret/push-jobs.json
 * when that variable is unset. Neither file belongs in source or git.
 */
public final class MilkPushPaths {

	private MilkPushPaths() {
	}

	public static Path credentials() {
		return configured("FIREBASE_SERVICE_ACCOUNT", Path.of("secret", "firebase-service-account.json"));
	}

	public static Path jobs() {
		return configured("MILK_PUSH_JOBS", Path.of("secret", "push-jobs.json"));
	}

	private static Path configured(String name, Path fallback) {
		String value = System.getenv(name);
		if (value == null || value.isBlank()) {
			return fallback;
		}
		return Path.of(value.trim());
	}
}
