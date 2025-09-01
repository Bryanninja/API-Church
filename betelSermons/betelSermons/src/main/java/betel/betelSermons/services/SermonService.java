package betel.betelSermons.services;

import betel.betelSermons.entity.Sermon;
import betel.betelSermons.entity.SermonDTO;
import betel.betelSermons.repositories.SermonRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class SermonService {

    @Autowired
    private final SermonRepository repo;


    //Conversão Entity -> DTO
    private SermonDTO toDTO(Sermon entity){
        return new SermonDTO(
                entity.getId(),
                entity.getTitle(),
                entity.getSummary(),
                entity.getImageUrl(),
                entity.getVideoUrl(),

                entity.getDate()
        );
    }

    //Conversão DTO -> Entity
    private Sermon toEntity(SermonDTO dto){
        Sermon sermon = new Sermon();
        sermon.setTitle(dto.getTitle());
        sermon.setSummary(dto.getSummary());
        sermon.setImageUrl(dto.getImageUrl());
        sermon.setVideoUrl(dto.getVideoUrl());
        sermon.setDate(dto.getDate());
        return sermon;
    }

    //create
    public SermonDTO create(SermonDTO dto){
        Sermon entity = toEntity(dto);
        Sermon saved = repo.save(entity);
        return toDTO(saved);
    }

    //listar todos
    public List<SermonDTO> findAll(){
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public SermonDTO findById(Long id){
        Sermon sermon = repo.findById(id)
                .orElseThrow(()-> new RuntimeException("Sermon not found"));
        return toDTO(sermon);
    }



    public SermonDTO update(Long id, SermonDTO dto){
        Sermon sermon = repo.findById(id).orElseThrow(()-> new RuntimeException("Sermão não encontrado"));
        sermon.setTitle(dto.getTitle());
        sermon.setSummary(dto.getSummary());
        sermon.setImageUrl(dto.getImageUrl());
        sermon.setVideoUrl(dto.getVideoUrl());
        sermon.setDate(dto.getDate());

        Sermon updated = repo.save(sermon);
        return toDTO(updated);
    }

    public void delete(Long id) {repo.deleteById(id);}

    
}
