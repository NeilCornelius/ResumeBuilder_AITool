package com.resume.resume_backend;

import com.resume.resume_backend.service.ResumeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

@SpringBootTest
class AiResumeGeneratorApplicationTests {

    @Autowired
    private ResumeService resumeService;

	@Test
	void contextLoads() throws IOException {
        resumeService.generateResumeResponse("I'm a software developer with 3.5 years of experience in Zoho in backend system with Java, J2EE and SpringBoot experience");
	}

}
