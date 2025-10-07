package com.example.scanner.controller;

import com.example.scanner.model.ScanResult;
import com.example.scanner.model.ScanTextRequest;
import com.example.scanner.util.Language;
import com.example.scanner.service.ScanService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class ScanController {

    private final ScanService scanService;

    public ScanController(ScanService scanService) {
        this.scanService = scanService;
    }

    @PostMapping(value = "/scan/text", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ScanResult scanText(@Valid @RequestBody ScanTextRequest req) {
        Language lang = Language.valueOf(req.getLanguage().toUpperCase());
        return scanService.scanText(lang, req.getCode(), req.getFilename());
    }

    @PostMapping(value = "/scan/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ScanResult scanUpload(@RequestPart("file") MultipartFile file) throws Exception {
        return scanService.scanZip(file);
    }
}
