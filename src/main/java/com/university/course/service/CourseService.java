package com.university.course.service;

import com.university.course.entity.Course;
import com.university.course.exception.CourseNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class CourseService {

    // In-memory store (replaces a DB for this demo)
    private final Map<Integer, Course> courseStore = new HashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    // ── CREATE ────────────────────────────────────────────────────────────────

    public Course addCourse(Course course) {
        int id = idGenerator.getAndIncrement();
        course.setCourseId(id);
        courseStore.put(id, course);
        return course;
    }

    // ── READ ALL ──────────────────────────────────────────────────────────────

    public List<Course> getAllCourses() {
        return new ArrayList<>(courseStore.values());
    }

    // ── READ ONE ──────────────────────────────────────────────────────────────

    public Course getCourseById(int courseId) {
        Course course = courseStore.get(courseId);
        if (course == null) {
            throw new CourseNotFoundException("Course not found with ID: " + courseId);
        }
        return course;
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    public Course updateCourse(int courseId, Course updatedCourse) {
        if (!courseStore.containsKey(courseId)) {
            throw new CourseNotFoundException("Course not found with ID: " + courseId);
        }
        updatedCourse.setCourseId(courseId);
        courseStore.put(courseId, updatedCourse);
        return updatedCourse;
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    public void deleteCourse(int courseId) {
        if (!courseStore.containsKey(courseId)) {
            throw new CourseNotFoundException("Course not found with ID: " + courseId);
        }
        courseStore.remove(courseId);
    }

    // ── SEARCH BY TITLE ───────────────────────────────────────────────────────

    public List<Course> searchByTitle(String title) {
        List<Course> result = courseStore.values().stream()
                .filter(c -> c.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            throw new CourseNotFoundException("No courses found with title containing: " + title);
        }
        return result;
    }
}
