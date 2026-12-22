package com.example.lap6.Controller;

import com.example.lap6.Api.ApiResponse;
import com.example.lap6.Model.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
    ArrayList<Employee>employees=new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?>getEmployees(){
        return ResponseEntity.status(200).body(employees);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEmployee(@RequestBody @Valid Employee employee, Errors errors) {

        if (errors.hasErrors()) {
            String message =   errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        for (Employee e : employees) {

            if (e.getID().equals(employee.getID())) {
                return ResponseEntity.status(400).body("Employee already exists");
            }
        }

        employee.setOnLeave(false);
        employees.add(employee);
        return ResponseEntity.status(200).body("Employee added successfully");
    }


    @PutMapping("/update/{ID}")
    public ResponseEntity<?>updateEmployee(@PathVariable("ID") String ID, @RequestBody @Valid Employee employee, Errors errors){
    if (errors.hasErrors()){
        String message=errors.getFieldError().getDefaultMessage();
        return ResponseEntity.status(400).body(message);
    }
    for (Employee e:employees){
        if (e.getID().equals(employee.getID())){
            e.setName(employee.getName());
            e.setOnLeave(employee.isOnLeave());
            e.setAge(employee.getAge());
            e.setEmail(employee.getEmail());
            e.setHireDate(employee.getHireDate());
            e.setAnnualLeave(employee.getAnnualLeave());
            e.setPhoneNumber(employee.getPhoneNumber());

            return ResponseEntity.status(200).body(new ApiResponse("employee add successfully"));
        }
    }
    return ResponseEntity.status(400).body("employee not found");

    }

    @DeleteMapping("/delete/{ID}")
    public ResponseEntity<?>deleteEmployee(@PathVariable String ID) {
        for(int i=0;i<employees.size();i++){
            if (employees.get(i).getID().equals(ID)){
                employees.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("employee remove successfully"));
            }
        }
        return ResponseEntity.status(400).body("Employee not found");
    }
    @GetMapping("/position/{position}")
    public ResponseEntity<?>searchByPosition(@PathVariable String position){
        ArrayList<Employee>result=new ArrayList<>();
        if (!position.equals("supervisor")&& !position.equals("coordinator")){
            return ResponseEntity.status(400).body("Invalid position");
        }
        for (Employee e:employees){
            if (e.getPosition().equals(position)){
                result.add(e);

            }
        }
        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/getAge/{minAge}/{maxAge}")
    public ResponseEntity<?>getByAge(@PathVariable int minAge,@PathVariable int maxAge){
        if (minAge<=25||maxAge<=25||minAge>maxAge){
            return ResponseEntity.status(400).body("invalid age");
        }
        ArrayList<Employee>result=new ArrayList<>();

        for (Employee e:employees){
            if (e.getAge()>= minAge && e.getAge()<=maxAge){
                result.add(e);
            }
        }
        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/geAnnual/{ID}")
    public ResponseEntity<?> applyLeave(@PathVariable String ID) {

        for (Employee e : employees) {

            if (e.getID().equals(ID)) {

                if (e.isOnLeave()) {

                    return ResponseEntity.status(400).body("Employee is already on leave");
                }

                if (e.getAnnualLeave() < 1) {

                    return ResponseEntity.status(400).body("No annual leave remaining");
                }

                e.setOnLeave(true);

                e.setAnnualLeave(e.getAnnualLeave() - 1);

                return ResponseEntity.status(200) .body("Annual leave approved");
            }
        }

        return ResponseEntity.status(400).body("Employee not found");
    }
    @GetMapping("/no-leave")
    public ResponseEntity<?> getNoAnnualLeave() {

        ArrayList<Employee> result = new ArrayList<>();

        for (Employee e : employees) {

            if (e.getAnnualLeave() == 0) {

                result.add(e);
            }
        }

        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/promote/{requesterID}/{employeeID}")
    public ResponseEntity<?> promoteEmployee(@PathVariable String requesterID, @PathVariable String employeeID) {

        Employee requester = null;
        Employee employee = null;

        for (Employee e : employees) {

            if (e.getID().equals(requesterID)) {
                requester = e;
            }

            if (e.getID().equals(employeeID)) {
                employee = e;
            }
        }

        if (requester == null || employee == null) {

            return ResponseEntity.status(400).body("Employee not found");
        }

        if (!requester.getPosition().equals("supervisor")) {

            return ResponseEntity.status(400).body("Requester must be supervisor");
        }

        if (employee.getAge() < 30) {

            return ResponseEntity.status(400).body("Employee must be at least 30");
        }

        if (employee.isOnLeave()) {

            return ResponseEntity.status(400).body("Employee is on leave");
        }

        employee.setPosition("supervisor");

        return ResponseEntity.status(200).body("Employee promoted successfully");
    }
}
