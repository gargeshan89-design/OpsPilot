package com.opspilot.ticket;

import org.testcontainers.junit.jupiter.Testcontainers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Testcontainers(disabledWithoutDocker = true)
@Import(TestcontainersConfiguration.class)
@AutoConfigureMockMvc
@SpringBootTest
public class TicketApiTest {
 
    @Autowired
    MockMvc mvc;

    @Test
    void createAndReadsTicket() throws Exception {
    
      String location=  mvc.perform(post("/api/v1/tickets").contentType(MediaType.APPLICATION_JSON).content("""
                {"title":"Login fails","description":"test","priority":"HIGH"}
                """)).
                andExpect(status().isCreated()).
              andReturn().getResponse().getHeader("Location");
       
      mvc.perform(get(location)).andExpect(status().isOk()).
      andExpect(jsonPath("$.title").value("Login fails"));
            }
}
