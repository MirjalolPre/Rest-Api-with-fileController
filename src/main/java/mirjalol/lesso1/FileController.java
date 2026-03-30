package mirjalol.lesso1;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.UUID;

@RestController
@RequestMapping("/files")
public class FileController {
    private final String uploadDir = System.getProperty("user.dir") + "/uploads/";
    @PostMapping("/upload")
    public Upload upload(@RequestParam("file") MultipartFile file)
    throws IOException
    {
        String originalName = file.getOriginalFilename();
        String generatedName = UUID.randomUUID()+ "_" + originalName;
        File folder = new File(uploadDir);
        if (!folder.exists()) {
            folder.mkdir();
        }
        File dest = new File(uploadDir + generatedName);
        file.transferTo(dest);
        return new Upload(
                originalName,
                generatedName,
                file.getSize(),
                file.getContentType(),
                uploadDir + generatedName);
    }


    @GetMapping("/download")
    public ResponseEntity<Resource> download(@RequestParam String path) throws Exception {

        Path filePath = Path.of(path);
        Resource resource = new UrlResource(filePath.toUri());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);

    }


}
