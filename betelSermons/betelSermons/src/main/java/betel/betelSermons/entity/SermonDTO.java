package betel.betelSermons.entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SermonDTO {

    private Long id; // pode ser nulo na criação, mas útil na resposta

    @NotBlank(message = "O título é obrigatório")
    private String title;

    @NotBlank(message = "A descrição é obrigatória")
    private String summary;

    @NotBlank(message = "A URL da Imagem é obrigatória")
    private String imageUrl;

    private String videoUrl;

    @NotNull(message = "A data é obrigatória")
    private LocalDate date;
}
