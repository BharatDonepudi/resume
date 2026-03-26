package com.bharat.resume;

import com.bharat.resume.controller.ResumeController;
import com.bharat.resume.service.ResumeService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ResumeApplicationTests {

    private final MockMvc mockMvc = MockMvcBuilders
            .standaloneSetup(new ResumeController(new ResumeService()))
            .build();

    @Test
    void resumeEndpointReturnsStructuredJson() throws Exception {
        mockMvc.perform(get("/resume"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("Bharat Vamsi Donepudi"))
                .andExpect(jsonPath("$.title").value("Senior Software Engineer"))
                .andExpect(jsonPath("$.skills[0]").value("Java"))
                .andExpect(jsonPath("$.experiences[0].company").value("Infinite Computer Solutions"));
    }
}
