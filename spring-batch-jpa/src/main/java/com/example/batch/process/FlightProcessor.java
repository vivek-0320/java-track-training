package com.example.batch.process;

import com.example.batch.entity.InputFlight;
import com.example.batch.entity.ProcessedFlight;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

import java.time.LocalTime;

public class FlightProcessor implements ItemProcessor<InputFlight, ProcessedFlight> {

    @Override
    public @Nullable ProcessedFlight process(InputFlight item) throws Exception {
        System.out.println("Processing... " + item.flightNumber());
        String src = item.source().trim().toUpperCase();
        String dst = item.destination().trim().toUpperCase();
        LocalTime departureTime = LocalTime.parse(item.time().trim());
        return new ProcessedFlight(
                null,
                item.flightNumber().trim(),
                item.airline().trim(),
                src,
                dst,
                item.baseFare(),
                departureTime
        );
    }
}
