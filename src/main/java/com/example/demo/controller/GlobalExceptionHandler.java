//package com.example.demo.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.RequestMapping;
//
/// /@RestControllerAdvice
//@Controller
//public class GlobalExceptionHandler {
//
////    @ExceptionHandler(Exception.class)
////    public ResponseEntity<String> handleException(Exception ex) {
////        Map<String, Object> response = new HashMap<>();
////        response.put("timestamp", LocalDateTime.now());
////        response.put("status", 500);
////        response.put("error", "Internal Server Error");
////        response.put("message", "Something went wrong");
////        response.put("details", ex.getMessage());
////
////        return ResponseEntity
////                .status(HttpStatus.INTERNAL_SERVER_ERROR)
////                .body(response.toString());
//
//
//    @RequestMapping("/error")
//    public String handleError() {
//        return "error";
//    }
//
//
//}
