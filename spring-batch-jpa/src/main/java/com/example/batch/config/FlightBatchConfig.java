package com.example.batch.config;

import com.example.batch.entity.InputFlight;
import com.example.batch.entity.ProcessedFlight;
import com.example.batch.process.FlightProcessor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.sql.Time;

@Configuration
public class  FlightBatchConfig {
    @Bean
    public FlatFileItemReader<InputFlight> flightReader() {
        return new FlatFileItemReaderBuilder<InputFlight>()
                .name("flightReader")
                .resource(new ClassPathResource("flights.csv"))
                .delimited()
                .names("flightNumber", "airline", "source", "destination", "baseFare", "time")
                .targetType(InputFlight.class)
                .linesToSkip(1)
                .build();
    }

    @Bean FlightProcessor flightProcessor() {
        return new FlightProcessor();
    }

    @Bean
    public JdbcBatchItemWriter<ProcessedFlight> flightWriter(DataSource dataSource) {
        String sql = """
                INSERT INTO flights (
                    flight_number, airline, source, destination,
                     base_fare, departure_time
                ) VALUES (?, ?, ?, ?, ?, ?)
                """;

        return new JdbcBatchItemWriterBuilder<ProcessedFlight>()
                .dataSource(dataSource)
                .sql(sql)
                .itemPreparedStatementSetter((flight, ps) -> {
                    ps.setString(1, flight.flightNumber());
                    ps.setString(2, flight.airline());
                    ps.setString(3, flight.source());
                    ps.setString(4, flight.destination());
                    ps.setDouble(5, flight.baseFare());
                    ps.setTime(6, Time.valueOf(flight.departureTime()));
                })
                .build();

    }

    @Bean
    public Step flightStep(
            JobRepository jobRepository,
            PlatformTransactionManager platformTransactionManager,
            FlatFileItemReader<InputFlight> flightReader,
            FlightProcessor flightProcessor,
            JdbcBatchItemWriter<ProcessedFlight> flightWriter
    ) {

        return new StepBuilder("flightStep", jobRepository)
                .<InputFlight, ProcessedFlight>chunk(10, platformTransactionManager)
                .reader(flightReader)
                .processor(flightProcessor)
                .writer(flightWriter)
                .build();


    }

    @Bean
    public Job flightJob(JobRepository jobRepository, Step flightStep) {
        return new JobBuilder("flightJob", jobRepository)
                .start(flightStep)
                .build();
    }
}
