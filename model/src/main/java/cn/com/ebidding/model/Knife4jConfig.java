package cn.com.ebidding.model; // 包名根据你实际情况调整

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
// 注意：Spring Boot 3 通常不需要引入这个特定的 properties 类，直接用 OpenAPI Bean 即可

@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("采购计划系统 API 文档")
                        .description("临时测试接口文档")
                        .version("1.0")
                        .contact(new Contact().name("钟哲皓")));
    }
}