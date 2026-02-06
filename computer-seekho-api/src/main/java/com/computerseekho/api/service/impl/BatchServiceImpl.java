package com.computerseekho.api.service.impl;

import com.computerseekho.api.dto.request.BatchCreateRequestDTO;
import com.computerseekho.api.entity.Batch;
import com.computerseekho.api.entity.Course;
import com.computerseekho.api.repository.BatchRepository;
import com.computerseekho.api.repository.CourseRepository;
import com.computerseekho.api.service.BatchService;
import com.computerseekho.api.service.CourseService;
import com.computerseekho.api.service.FileStorageServices;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BatchServiceImpl implements BatchService {

    private final BatchRepository batchRepository;
    private final CourseRepository courseRepository;
    private final FileStorageServices fileStorageServices;


    public BatchServiceImpl(BatchRepository batchRepository,
                            FileStorageServices fileStorageServices,CourseRepository courseRepository) {
        this.batchRepository = batchRepository;
        this.courseRepository = courseRepository;

        this.fileStorageServices = fileStorageServices;
    }


    // CREATE
    @Override
    public Batch createBatchWithImage(
            String batchName,
            LocalDate batchStartDate,
            LocalDate batchEndDate,
            Integer courseId,
            LocalDateTime presentationDate,
            LocalDateTime finalPresentationDate,
            BigDecimal courseFees,
            Boolean batchIsActive,
            MultipartFile batchLogo
    ) {

        Batch batch = new Batch();
        batch.setBatchName(batchName);
        batch.setBatchStartDate(batchStartDate);
        batch.setBatchEndDate(batchEndDate);
        batch.setPresentationDate(presentationDate);
        batch.setFinalPresentationDate(finalPresentationDate);
        batch.setCourseFees(courseFees);
        batch.setBatchIsActive(batchIsActive != null ? batchIsActive : true);

        // Map course if provided
        if (courseId != null) {
            Course course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new RuntimeException("Course not found"));
            batch.setCourse(course);
        }

        // Store batch logo
        if (batchLogo != null && !batchLogo.isEmpty()) {
            String logoUrl = fileStorageServices.storeBatchImage(batchLogo, batchName);
            batch.setBatchLogoUrl(logoUrl);
        }

        return batchRepository.save(batch);
    }
    // READ ALL
    @Override
    public List<Batch> getAllBatches() {
        return batchRepository.findAll();
    }

    // READ BY ID
    @Override
    public Batch getBatchById(Integer id) {
        return batchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Batch not found"));
    }

    // UPDATE
//    @Override
//    public Batch updateBatch(Integer id, Batch batch) {
//        Batch existing = getBatchById(id);
//
//        // Delete old logo if a new one is provided
//        if (batch.getBatchLogoUrl() != null &&
//                !batch.getBatchLogoUrl().equals(existing.getBatchLogoUrl()) &&
//                existing.getBatchLogoUrl() != null) {
//            try {
//
//            } catch (Exception e) {
//                System.err.println("Failed to delete old batch logo: " + e.getMessage());
//            }
//        }
//
//        existing.setBatchName(batch.getBatchName());
//        existing.setBatchStartDate(batch.getBatchStartDate());
//        existing.setBatchEndDate(batch.getBatchEndDate());
//        existing.setCourse(batch.getCourse());
//        existing.setPresentationDate(batch.getPresentationDate());
//        existing.setFinalPresentationDate(batch.getFinalPresentationDate());
//        existing.setCourseFees(batch.getCourseFees());
//        existing.setCourseFeesFrom(batch.getCourseFeesFrom());
//        existing.setCourseFeesTo(batch.getCourseFeesTo());
//        existing.setBatchIsActive(batch.getBatchIsActive());
//        existing.setBatchLogoUrl(batch.getBatchLogoUrl());
//
//        return batchRepository.save(existing);
//    }


    @Override
    public Batch updateBatchWithImage(
            Integer id,
            String batchName,
            LocalDate batchStartDate,
            LocalDate batchEndDate,
            Integer courseId,
            LocalDateTime presentationDate,
            LocalDateTime finalPresentationDate,
            BigDecimal courseFees,
            Boolean batchIsActive,
            MultipartFile batchLogo
    ) {

        Batch batch = batchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Batch not found"));

        batch.setBatchName(batchName);
        batch.setBatchStartDate(batchStartDate);
        batch.setBatchEndDate(batchEndDate);
        batch.setPresentationDate(presentationDate);
        batch.setFinalPresentationDate(finalPresentationDate);
        batch.setCourseFees(courseFees);
        batch.setBatchIsActive(batchIsActive);

        if (courseId != null) {
            Course course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
            batch.setCourse(course);
        }

        if (batchLogo != null && !batchLogo.isEmpty()) {
            String imagePath = fileStorageServices.storeBatchImage(batchLogo, batchName);
            batch.setBatchLogoUrl(imagePath);
        }

        return batchRepository.save(batch);
    }
    // DELETE (Hard delete)
    @Override
    public void deleteBatch(Integer id) {
        // Get batch to delete its logo
        Batch batch = getBatchById(id);

        // Delete logo file if exists
        if (batch.getBatchLogoUrl() != null) {
            try {

            } catch (Exception e) {
                System.err.println("Failed to delete batch logo: " + e.getMessage());
            }
        }

        batchRepository.deleteById(id);
    }

    // SEARCH
    @Override
    public List<Batch> searchBatch(String keyword) {
        return batchRepository.findByBatchNameContainingIgnoreCase(keyword);
    }
}