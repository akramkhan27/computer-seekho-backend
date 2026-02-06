package com.computerseekho.api.service;

import com.computerseekho.api.dto.request.BatchCreateRequestDTO;
import com.computerseekho.api.entity.Batch;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface BatchService {
    Batch createBatchWithImage(
            String batchName,
            LocalDate batchStartDate,
            LocalDate batchEndDate,
            Integer courseId,
            LocalDateTime presentationDate,
            LocalDateTime finalPresentationDate,
            BigDecimal courseFees,
            Boolean batchIsActive,
            MultipartFile batchLogo
    );

    List<Batch> getAllBatches();

    Batch getBatchById(Integer id);

//
Batch updateBatchWithImage(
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
);

    void deleteBatch(Integer id);

    List<Batch> searchBatch(String keyword);
}
