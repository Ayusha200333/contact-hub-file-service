package lk.ijse.file_service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/files")
public class FileController {

    private final FileRepository fileRepository;

    public FileController(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    @PostMapping("/upload")
    public ResponseEntity<FileMetaData> uploadFile(@RequestParam("file") MultipartFile file) {
        String simulatedCloudUrl = "https://storage.googleapis.com/my-bucket/" + file.getOriginalFilename();

        FileMetaData metaData = new FileMetaData(file.getOriginalFilename(), simulatedCloudUrl);
        FileMetaData savedData = fileRepository.save(metaData);

        return ResponseEntity.ok(savedData);
    }

    @GetMapping
    public List<FileMetaData> getAllFiles() {
        return fileRepository.findAll();
    }
}