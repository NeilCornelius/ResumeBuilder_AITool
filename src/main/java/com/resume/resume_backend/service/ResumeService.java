package com.resume.resume_backend.service;

import java.io.IOException;
import java.util.Map;

import org.json.JSONObject;

public interface ResumeService {
    Map<String, Object> generateResumeResponse(String resumeDesc) throws IOException;
}
