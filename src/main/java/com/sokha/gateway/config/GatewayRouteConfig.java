package com.sokha.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
//public class GatewayRouteConfig {
//
//    @Bean
//    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
//        return builder
//                .routes()
//                .route("customer", predicateSpec -> predicateSpec
//                        .path("/cs-api/**")
//                        .filters(gatewayFilterSpec -> gatewayFilterSpec
//                                .rewritePath("/cs-api/(?<segment>.*)", "/${segment}")
//
//                        )
//                        .uri("lb://customer")
//                )
//                .route("account", predicateSpec -> predicateSpec
//                        .path("/as-api/**")
//                        .filters(gatewayFilterSpec -> gatewayFilterSpec
//                                .rewritePath("/as-api/(?<segment>.*)", "/${segment}")
//
//                        )
//                        .uri("lb://account")
//                )
//                .build();
//    }
//
//}
