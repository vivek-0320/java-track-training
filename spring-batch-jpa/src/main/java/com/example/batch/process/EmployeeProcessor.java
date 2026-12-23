//package com.example.batch.process;
//
//import com.example.batch.entity.Employee;
//import jakarta.annotation.Nullable;
//import org.springframework.batch.infrastructure.item.ItemProcessor;
//import org.springframework.stereotype.Component;
//
//@Component
//public class EmployeeProcessor implements ItemProcessor<Employee, Employee> {
//    @Override
//    public @Nullable Employee process(Employee item) throws Exception {
//        System.out.println("Processsing...! "+item);
//        item.setName(item.getName().trim().toLowerCase());
//        item.setSalary(item.getSalary()*1.10);
//        return item;
//    }
//}
