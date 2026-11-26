package tn.iteam;

import ch.qos.logback.core.net.SyslogOutputStream;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.http.converter.json.GsonBuilderUtils;

@EnableEurekaServer
@SpringBootApplication
public class MsDiscoveryApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsDiscoveryApplication.class, args);
        System.out.println("***MS Discovery started successfully***");

    }

}
