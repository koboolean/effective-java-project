package part1.chapter01.item01;

import com.koboolean.hello.ChineseHelloService;
import com.koboolean.hello.HelloService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public HelloService helloService() {
        return new ChineseHelloService();
    }

}
