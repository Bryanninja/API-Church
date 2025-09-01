package betel.betelSermons.controllers;

import betel.betelSermons.entity.FileUploadResponseDTO;
import betel.betelSermons.services.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/files")
public class FileController {

    @Autowired
    private FileStorageService fileStorageService;

    @PostMapping("/upload")
    public ResponseEntity<FileUploadResponseDTO> uploadFile(@RequestParam("file")MultipartFile file){
        // 1. Salva o arquivo usando o serviço e obtém o nome único
        String filename = fileStorageService.save(file);

        // 2. Constrói a URL completa para acessar o arquivo
        String fileDownloadUri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/images/")
                .path(filename)
                .toUriString();

        // 3. Retorna o nome do arquivo e a URL completa
        FileUploadResponseDTO response = new FileUploadResponseDTO(filename, fileDownloadUri);

        return  ResponseEntity.ok(response);

    }
}
