package com.cms.model;

import java.util.Arrays;
import java.util.Optional;

public enum CourseStatus {
	ACTIVE, INACTIVE, COMPLETED, CANCELLED;

	public static Optional<CourseStatus> fromString(String value) {
		if (value == null || value.isBlank()) {
			return Optional.empty();
		}
		String normalized = value.trim();
		return Arrays.stream(values())
				.filter(status -> status.name().equalsIgnoreCase(normalized))
				.findFirst();
	}
}
