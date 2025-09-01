package betel.betelSermons.services;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageService {
    // Define o caminho para a pasta onde as imagens serão salvas.
    private final Path root = Paths.get("sermon-images");

    public FileStorageService(){
        try {
            //cria o diretório se ele não existir
            if(!Files.exists(root)){
                Files.createDirectory(root);
            }
        } catch (IOException e){
            throw new RuntimeException("Não foi possivel inicializar a pasta para upload!", e);
        }
    }

    public String save(MultipartFile file){
        try{
            //pega a extensão do arquivo original (ex: .jpg, .png)
            String originalFilename = file.getOriginalFilename();
            String extesion = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extesion = originalFilename.substring(originalFilename.lastIndexOf("."));
            }

            // Gera um nome de arquivo único para evitar conflitos
            String uniqueFilename = UUID.randomUUID().toString() + extesion;

            // Copia o arquivo recebido para o nosso diretorio de destino
            Files.copy(file.getInputStream(), this.root.resolve(uniqueFilename));

            //retorna apenas o nome do arquivo salvo
            return uniqueFilename;
        }catch (Exception e){
            throw new RuntimeException("Não foi possivel salvar a imagem. Erro" + e.getMessage());
        }
    }
}
