package com.peliculas.catalogo.services;

import java.io.InputStream;

import org.springframework.http.ResponseEntity;

import jakarta.annotation.Resource;

public interface IUploadFileService {
    public void save(String fileName, InputStream bytes);
    public ResponseEntity<Resource> get(String fileName);
}   