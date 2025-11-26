package financial.service.api.infra.springdoc;

import io.swagger.v3.oas.models.media.IntegerSchema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Pageable;

@Configuration
public class PageableConfig {

    @Bean
    public OperationCustomizer customizePageable() {
        return (operation, handlerMethod) -> {

            if (handlerMethod.getMethodParameters() != null) {
                for (var param : handlerMethod.getMethodParameters()) {


                    if (param.getParameterType().equals(Pageable.class)) {


                        operation.getParameters().removeIf(p -> p.getName().equals("paginacao"));


                        operation.addParametersItem(new Parameter()
                                .name("page")
                                .description("Número da página (0..N)")
                                .schema(new IntegerSchema())
                                .in("query"));


                        operation.addParametersItem(new Parameter()
                                .name("size")
                                .description("Quantidade de registros por página")
                                .schema(new IntegerSchema())
                                .in("query"));


                        operation.addParametersItem(new Parameter()
                                .name("sort")
                                .description("Ordenação: campo,asc ou campo,desc")
                                .schema(new StringSchema())
                                .in("query"));
                    }
                }
            }

            return operation;
        };
    }
}