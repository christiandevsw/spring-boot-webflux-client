package com.dojo.springbootwebfluxclient.client.app;

import com.dojo.springbootwebfluxclient.client.app.handler.ProductoHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class RouterConfig {

    @Bean
    public RouterFunction<ServerResponse> rutas(ProductoHandler handler){
        return RouterFunctions.route(GET("/api/client"),handler::listar)
                .andRoute(GET("/api/client/{id}"),handler::ver)
                .andRoute(POST("/api/client"),handler::crear)
                .andRoute(PUT("/api/client/{id}"),handler::editar)
                .andRoute(DELETE("/api/client/{id}"),handler::eliminar);
    }
}
