package com.xinput.init.controller;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DownloadController {

        private static final String DIR = "./var"; // 请修改为实际路径

            @GetMapping("/d")
                public void download(HttpServletResponse response) throws IOException {
                            Path dir = Paths.get(DIR);
                                    if (!Files.exists(dir) || !Files.isDirectory(dir)) {
                                                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                                                                return;
                                    }

                                            response.setContentType("application/zip");
                                                    response.setHeader("Content-Disposition", "attachment; filename=\"files.zip\"");

                                                            try (ZipOutputStream zos = new ZipOutputStream(response.getOutputStream())) {
                                                                            Files.list(dir).filter(Files::isRegularFile).forEach(path -> {
                                                                                                try {
                                                                                                                        zos.putNextEntry(new ZipEntry(path.getFileName().toString()));
                                                                                                                                            Files.copy(path, zos);
                                                                                                                                                                zos.closeEntry();
                                                                                                } catch (IOException e) {
                                                                                                                        throw new UncheckedIOException(e);
                                                                                                                         
                                                                                                }
                                                                            });
                                    }
                }
}