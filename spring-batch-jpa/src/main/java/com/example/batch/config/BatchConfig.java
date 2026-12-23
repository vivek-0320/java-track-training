//package com.example.batch.config;
//
//import javax.sql.DataSource;
//
//import org.springframework.batch.core.job.Job;
//import org.springframework.batch.core.job.builder.JobBuilder;
//import org.springframework.batch.core.repository.JobRepository;
//import org.springframework.batch.core.step.Step;
//import org.springframework.batch.core.step.builder.StepBuilder;
//import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
//import org.springframework.batch.infrastructure.item.database.builder.JdbcBatchItemWriterBuilder;
//import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
//import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.transaction.PlatformTransactionManager;
//
//import com.example.batch.entity.Employee;
//import com.example.batch.process.EmployeeProcessor;
//
//@Configuration
//public class BatchConfig {
//    @Bean
//    public FlatFileItemReader<Employee> employeeReader(){
//        return new FlatFileItemReaderBuilder<Employee>()
//                .name("employeereader")
//                .resource(new ClassPathResource("employee.csv"))
//                .delimited()
//                .names("id","name","email","salary")
//                .targetType(Employee.class)
//                .linesToSkip(1)
//                .build();
//    }
//    @Bean
//    public JdbcBatchItemWriter<Employee> employeeWriter(DataSource dataSource){
//        return new JdbcBatchItemWriterBuilder<Employee>().dataSource(dataSource).sql(
//                """
//                insert into employee_processed (id,name,email,salary) values (:id,:name,:email,:salary)
//                """).beanMapped().build();
//
//    }
//    @Bean
//    public Step employeeStep(JobRepository jobRepository,PlatformTransactionManager platformTransactionManager,
//                             FlatFileItemReader< Employee>empReader,EmployeeProcessor processor,JdbcBatchItemWriter<Employee>writer
//    ) {
//
//        return new StepBuilder("employeeStep",jobRepository)
//                .<Employee,Employee>chunk(10,platformTransactionManager)
//                .reader(empReader)
//                .processor(processor)
//                .writer(writer)
//                .build();
//
//
//    }
//    @Bean
//    public Job employeeJob(JobRepository jobRepository,Step employeeStep) {
//        return new JobBuilder("employeeJob",jobRepository).start(employeeStep).build();
//    }
//}