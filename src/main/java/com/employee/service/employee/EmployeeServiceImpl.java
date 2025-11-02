package com.employee.service.employee;

import com.employee.error.ResourceNotFound;
import com.employee.model.Employee;
import com.employee.model.User;
import com.employee.repository.EmployeeRepository;
import com.employee.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    public EmployeeRepository employeeRepository;

    @Autowired
    public UserRepository userRepository;

    @Autowired
    public PasswordEncoder passwordEncoder;

    @Override
    public Employee register(Employee employee, Long id) {
      List<Employee> employee1 =  employeeRepository.findByEmail(employee.getEmail());
        if(employee1.isEmpty()){

            Optional<User> user = userRepository.findById(id);

            if(user.isEmpty()){
                throw new ResourceNotFound("Admin must create an account on companies platform");
            }

            employee.setPassword(passwordEncoder.encode(employee.getPassword()));

            employee.setUser(user.get());

            return employeeRepository.save(employee);
        }
        throw new ResourceNotFound("Email already exist");

    }


}
