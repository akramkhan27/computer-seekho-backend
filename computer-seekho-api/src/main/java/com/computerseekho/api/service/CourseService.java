package com.computerseekho.api.service;

import com.computerseekho.api.dto.request.CourseCreateRequestDTO;
import com.computerseekho.api.dto.request.CourseUpdateRequestDTO;
import com.computerseekho.api.dto.response.CourseResponseDTO;
import com.computerseekho.api.entity.Course;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface CourseService {

    CourseResponseDTO createCourseWithImage(
            String courseName,
            String courseDescription,
            Integer courseDuration,
            BigDecimal courseFees,
            LocalDate courseFeesFrom,
            LocalDate courseFeesTo,
            String courseSyllabus,
            String ageGrpType,
            Integer videoId,
            MultipartFile coverPhoto
    );

    CourseResponseDTO updateCourseWithImage(
            Integer courseId,
            String courseName,
            String courseDescription,
            Integer courseDuration,
            BigDecimal courseFees,
            LocalDate courseFeesFrom,
            LocalDate courseFeesTo,
            String courseSyllabus,
            String ageGrpType,
            Integer videoId,
            MultipartFile coverPhoto
    );


    List<CourseResponseDTO> getAllCourses();

    List<CourseResponseDTO> getActiveCourses();

    CourseResponseDTO getCourseById(Integer courseId);
    Course getCourseEntityById(Integer id);
    void deleteCourse(Integer courseId);
}
