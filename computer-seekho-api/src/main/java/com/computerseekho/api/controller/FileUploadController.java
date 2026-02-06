//package com.computerseekho.api.controller;
//
//import com.computerseekho.api.dto.response.ImageResponseDTO;
////import com.computerseekho.api.service.FileStorageService;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
////@RestController
////@RequestMapping("/api")
////@CrossOrigin(origins = "*")
////public class FileUploadController {
////
////    private final FileStorageService fileStorageService;
////
////    public FileUploadController(FileStorageService fileStorageService) {
////        this.fileStorageService = fileStorageService;
////    }
////
////    @PostMapping("/upload")
////    public ResponseEntity<ImageResponseDTO> uploadFile(@RequestParam("file") MultipartFile file) {
////        try {
////            String fileName = fileStorageService.storeFile(file);
////
////            // Return DTO with null ID since this is a direct file upload
////            return new ResponseEntity<>(new ImageResponseDTO(null, fileName), HttpStatus.OK);
////        } catch (Exception e) {
////            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
////        }
////    }
////}
////package com.computerseekho.api.controller;
//
//import com.computerseekho.api.dto.response.ImageResponseDTO;
//import com.computerseekho.api.service.FileStorageServices;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin(origins = "*")
//public class FileUploadController {
//
//    private final FileStorageServices fileStorageServices;
//
//    public FileUploadController(FileStorageServices fileStorageServices) {
//        this.fileStorageServices = fileStorageServices;
//    }
//
//    // Generic upload (example: course image)
//    @PostMapping("/upload/course")
//    public ResponseEntity<ImageResponseDTO> uploadCourseImage(@RequestParam("file") MultipartFile file,
//                                                              @RequestParam("courseName") String courseName) {
//        try {
//            String filePath = fileStorageServices.storeCourseImage(file, courseName);
//            return new ResponseEntity<>(new ImageResponseDTO(null, filePath), HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//    // Generic upload (example: batch image)
//    @PostMapping("/upload/batch")
//    public ResponseEntity<ImageResponseDTO> uploadBatchImage(@RequestParam("file") MultipartFile file,
//                                                             @RequestParam("batchName") String batchName) {
//        try {
//            String filePath = fileStorageServices.storeBatchImage(file, batchName);
//            return new ResponseEntity<>(new ImageResponseDTO(null, filePath), HttpStatus.OK);
//        } catch (Exception e) {
//            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//}
