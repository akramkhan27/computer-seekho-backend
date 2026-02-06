package com.computerseekho.api.service.impl;

import com.computerseekho.api.dto.request.CourseCreateRequestDTO;
import com.computerseekho.api.dto.request.CourseUpdateRequestDTO;
import com.computerseekho.api.dto.response.CourseResponseDTO;
import com.computerseekho.api.entity.Course;
import com.computerseekho.api.repository.CourseRepository;
import com.computerseekho.api.service.CourseService;
import com.computerseekho.api.service.FileStorageServices;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final FileStorageServices fileStorageServices;


    @Override
    public CourseResponseDTO createCourseWithImage(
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
    ) {

        Course course = new Course();
        course.setCourseName(courseName);
        course.setCourseDescription(courseDescription);
        course.setCourseDuration(courseDuration);
        course.setCourseFees(courseFees);
        course.setCourseFeesFrom(courseFeesFrom);
        course.setCourseFeesTo(courseFeesTo);
        course.setCourseSyllabus(courseSyllabus);
        course.setAgeGrpType(ageGrpType);
        course.setVideoId(videoId);

        String coverPhotoUrl = null;
        if (coverPhoto != null && !coverPhoto.isEmpty()) {
            coverPhotoUrl = fileStorageServices.storeCourseImage(coverPhoto, courseName);
        }

        course.setCoverPhoto(coverPhotoUrl);

        return mapToDTO(courseRepository.save(course));
    }



    @Override
    public CourseResponseDTO updateCourseWithImage(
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
    ) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setCourseName(courseName);
        course.setCourseDescription(courseDescription);
        course.setCourseDuration(courseDuration);
        course.setCourseFees(courseFees);
        course.setCourseFeesFrom(courseFeesFrom);
        course.setCourseFeesTo(courseFeesTo);
        course.setCourseSyllabus(courseSyllabus);
        course.setAgeGrpType(ageGrpType);
        course.setVideoId(videoId);

        // 🔥 Image update only if new image provided
        if (coverPhoto != null && !coverPhoto.isEmpty()) {

            // OPTIONAL: delete old image here

            String imagePath = fileStorageServices.storeCourseImage(
                    coverPhoto, courseName
            );
            course.setCoverPhoto(imagePath);
        }

        Course updated = courseRepository.save(course);
        return mapToDTO(updated);

    }


    @Override
    public List<CourseResponseDTO> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseResponseDTO> getActiveCourses() {
        return courseRepository.findByCourseIsActiveTrue()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CourseResponseDTO getCourseById(Integer courseId) {
        return mapToDTO(courseRepository.findById(courseId).orElseThrow());
    }

    private CourseResponseDTO mapToDTO(Course course) {
        CourseResponseDTO dto = new CourseResponseDTO();
        dto.setCourseId(course.getCourseId());
        dto.setCourseDescription((course.getCourseDescription()));
        dto.setCourseName(course.getCourseName());
        dto.setCourseDuration(course.getCourseDuration());
        dto.setCourseFees(course.getCourseFees());
        dto.setCourseIsActive(course.getCourseIsActive());
        dto.setAgeGrpType(course.getAgeGrpType());
        dto.setCoverPhoto(course.getCoverPhoto());
        dto.setCourseSyllabus(course.getCourseSyllabus());
        return dto;
    }
    @Override
    public Course getCourseEntityById(Integer id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    @Override
    public void deleteCourse(Integer courseId){
        courseRepository.deleteById(courseId);
    }
}
