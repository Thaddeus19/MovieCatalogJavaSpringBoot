package com.peliculas.catalogo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestParam;

import com.peliculas.catalogo.services.IUploadFileService;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class UploadFileController {

    @Autowired
    private IUploadFileService uploadFileService;

    @GetMapping("/file")
    public ResponseEntity<Resource> get(@RequestParam("fileName") String fileName){
        return uploadFileService.get(fileName);
    }
    
}
