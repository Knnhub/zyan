package com.example.demo.notify.service;

import java.io.InputStream;
import java.nio.file.Files;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.example.demo.notify.MilkPushPaths;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;

@Component
public class FirebaseMilkSender {

	private static final Logger log = LoggerFactory.getLogger(FirebaseMilkSender.class);

	private boolean ready;
	private boolean unavailable;

	public boolean send(String token, String title, String body) {
		if (!prepare()) {
			return false;
		}
		Message message = Message.builder()
				.setToken(token)
				.setNotification(Notification.builder().setTitle(title).setBody(body).build())
				.build();
		try {
			FirebaseMessaging.getInstance().send(message);
			return true;
		} catch (Exception ex) {
			log.warn("Milk push was not sent");
			return false;
		}
	}

	private boolean prepare() {
		if (ready) {
			return true;
		}
		if (unavailable) {
			return false;
		}
		synchronized (this) {
			if (ready || unavailable) {
				return ready;
			}
			if (!Files.isRegularFile(MilkPushPaths.credentials())) {
				unavailable = true;
				log.warn("Milk push skipped: Firebase credentials file is missing");
				return false;
			}
			try (InputStream in = Files.newInputStream(MilkPushPaths.credentials())) {
				FirebaseOptions options = FirebaseOptions.builder()
						.setCredentials(GoogleCredentials.fromStream(in))
						.build();
				if (FirebaseApp.getApps().isEmpty()) {
					FirebaseApp.initializeApp(options);
				}
				ready = true;
				return true;
			} catch (Exception ex) {
				unavailable = true;
				log.warn("Milk push skipped: Firebase could not start");
				return false;
			}
		}
	}
}
