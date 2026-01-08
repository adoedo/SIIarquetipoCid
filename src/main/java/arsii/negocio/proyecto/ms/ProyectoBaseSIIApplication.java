package arsii.negocio.proyecto.ms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Clase principal de la aplicación proyectoBaseSII
 * 
 * @author Adolfo Cid Pino
 * @version 1.0
 */
@SpringBootApplication
@EnableFeignClients(basePackages = {"arsii.negocio.proyecto.util.client", "arsii.negocio.proyecto.ms.cliente"})
@ComponentScan(basePackages = {"arsii.negocio.proyecto.ms", "arsii.negocio.proyecto.util"})
@EnableJpaRepositories(basePackages = {"arsii.negocio.proyecto.ms.repository", "arsii.negocio.proyecto.util.repository"})
@EntityScan(basePackages = {"arsii.negocio.proyecto.ms.entity", "arsii.negocio.proyecto.util.entity"})
public class ProyectoBaseSIIApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProyectoBaseSIIApplication.class, args);
	}

}

