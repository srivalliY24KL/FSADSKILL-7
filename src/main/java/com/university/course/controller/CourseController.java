package com.university.course.controller;

import com.university.course.entity.Course;
import com.university.course.exception.CourseNotFoundException;
import com.university.course.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Course CRUD Operations.
 * Base URL: /courses
 */
@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // ── 1. ADD COURSE  →  POST /courses ──────────────────────────────────────

    @PostMapping
    public ResponseEntity<Map<String, Object>> addCourse(@Valid @RequestBody Course course) {
        try {
            Course saved = courseService.addCourse(course);
            return buildResponse("Course added successfully", saved, HttpStatus.CREATED);
        } catch (Exception e) {
            return buildError("Failed to add course: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // ── 2. GET ALL COURSES  →  GET /courses ──────────────────────────────────

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            return buildError("No courses available", HttpStatus.NOT_FOUND);
        }
        return buildResponse("Courses retrieved successfully", courses, HttpStatus.OK);
    }

    // ── 3. GET COURSE BY ID  →  GET /courses/{id} ────────────────────────────

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getCourseById(@PathVariable int id) {
        try {
            Course course = courseService.getCourseById(id);
            return buildResponse("Course found", course, HttpStatus.OK);
        } catch (CourseNotFoundException e) {
            return buildError(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // ── 4. UPDATE COURSE  →  PUT /courses/{id} ───────────────────────────────

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateCourse(
            @PathVariable int id,
            @Valid @RequestBody Course course) {
        try {
            Course updated = courseService.updateCourse(id, course);
            return buildResponse("Course updated successfully", updated, HttpStatus.OK);
        } catch (CourseNotFoundException e) {
            return buildError(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return buildError("Failed to update course: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // ── 5. DELETE COURSE  →  DELETE /courses/{id} ────────────────────────────

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCourse(@PathVariable int id) {
        try {
            courseService.deleteCourse(id);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Course with ID " + id + " deleted successfully");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (CourseNotFoundException e) {
            return buildError(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // ── 6. SEARCH BY TITLE  →  GET /courses/search/{title} ───────────────────

    @GetMapping("/search/{title}")
    public ResponseEntity<Map<String, Object>> searchByTitle(@PathVariable String title) {
        try {
            List<Course> courses = courseService.searchByTitle(title);
            return buildResponse("Search results for: " + title, courses, HttpStatus.OK);
        } catch (CourseNotFoundException e) {
            return buildError(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // ── Helper: Build success response ───────────────────────────────────────

    private ResponseEntity<Map<String, Object>> buildResponse(
            String message, Object data, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", message);
        response.put("data", data);
        return new ResponseEntity<>(response, status);
    }

    // ── Helper: Build error response ─────────────────────────────────────────

    private ResponseEntity<Map<String, Object>> buildError(
            String message, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "error");
        response.put("message", message);
        return new ResponseEntity<>(response, status);
    }
}
