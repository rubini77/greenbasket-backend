package com.hcl.ecommerce;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ExtendWith(OutputCaptureExtension.class)
class EcommerceApplicationTests {

    @Test
    void contextLoads() {
        // Context bootstraps; failure here will be thrown by Spring.
    }

    @Test
    void mainLogsStartupMessage(CapturedOutput output) {
        // Avoid spinning up an embedded web server
        String[] args = new String[] { "--spring.main.web-application-type=NONE" };

        assertDoesNotThrow(() -> EcommerceApplication.main(args));

        // Assert on captured logs (works regardless of Logback/Log4j2/JUL)
        assertThat(output).asString().contains("Ecommerce project started!");
    }
}
