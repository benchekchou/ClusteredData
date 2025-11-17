package hamza.patient.net.clustereddata;

import hamza.patient.net.clustereddata.services.Test;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ClusteredDataApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClusteredDataApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(){
        return CommandLineRunner ->{
            Test t = new Test(1,true);
           int a= t.a();

        };
    }

}
