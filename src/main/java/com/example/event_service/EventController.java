package com.example.event_service;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
@RestController
public class EventController {
private final List<Student> studentsList = new ArrayList<>();
@GetMapping("/event")
public List<String> showEvents() {
List<String> events = new ArrayList<>();
events.add("DevOps Lab Internal Exam");
events.add("Cloud Integration Seminar");
return events;
}
@PostMapping("/register")
public String registerStudent(@RequestBody Student incomingStudent) {
studentsList.add(incomingStudent);
return "Registration successful for " + incomingStudent.getName() + " for the event: " +
incomingStudent.getRegisteredEvent();
}
//<-- NEW ENDPOINT: Fetch the full registration list
@GetMapping("/students")
public List<Student> getRegisteredStudents() {
return studentsList;
}
}

