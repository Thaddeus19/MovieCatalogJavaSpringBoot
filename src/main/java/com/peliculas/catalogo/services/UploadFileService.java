package com.peliculas.catalogo.services;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.peliculas.catalogo.exceptions.FileStorageException;

@Service
public class UploadFileService implements IUploadFileService {

    @Override
    public void save(String fileName, InputStream bytes) {
        try {
            deleteImage(fileName);
            Files.copy(bytes, resolvePath(fileName));
        } catch (IOException e) {
            e.printStackTrace();
            throw new FileStorageException("Error saving file " + fileName, e);
        }
    }

    /*
     * We use Optional because new UrlResource(resolvePath(fileName).toUri()) can fail due to:
     * - Malformed URL
     * - Non-existent file
     * - Invalid path
     * 
     * If we continue with null, we introduce a latent bug.
     */
    @Override
    public ResponseEntity<Resource> get(String fileName) {

        Optional<Resource> resourceOpt;

        try {
            resourceOpt = Optional.of(new UrlResource(resolvePath(fileName).toUri()));
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }

        return resourceOpt.filter(r -> r.exists() && r.isReadable())
                .map(r -> ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION,
                                "attachment; filename=\"" + r.getFilename() + "\"")
                        .body(r))
                .orElseGet(() -> ResponseEntity.notFound().build());

    }

    public void deleteImage(String fileName) {
        try {
            Files.deleteIfExists(resolvePath(fileName));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Path resolvePath(String fileName) {
        return Paths.get("files").resolve(fileName).toAbsolutePath();
    }

}