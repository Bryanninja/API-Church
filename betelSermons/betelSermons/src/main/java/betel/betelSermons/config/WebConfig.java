package betel.betelSermons.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry){
        // Esta linha mapeia a URL pública para o diretório físico
        // URL: /images/** // Diretório: sermon-images/ (na raiz do projeto)
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:sermon-images/");
    }
}
