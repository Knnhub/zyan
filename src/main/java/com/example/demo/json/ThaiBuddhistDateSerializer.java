package com.example.demo.json;

import java.time.chrono.ThaiBuddhistChronology;
import java.time.chrono.ThaiBuddhistDate;
import java.time.format.DateTimeFormatter;

import org.springframework.boot.jackson.JacksonComponent;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

@JacksonComponent
public class ThaiBuddhistDateSerializer extends ValueSerializer<ThaiBuddhistDate> {

	static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd")
			.withChronology(ThaiBuddhistChronology.INSTANCE);

	@Override
	public void serialize(ThaiBuddhistDate value, JsonGenerator gen, SerializationContext ctxt) {
		gen.writeString(value.format(FORMAT));
	}
}
