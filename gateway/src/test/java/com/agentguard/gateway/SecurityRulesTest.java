package com.agentguard.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Import(TestDatabaseConfig.class)
@AutoConfigureMockMvc
class SecurityRulesTest {

    private static final String LOOKUP = "/api/tools/customer-lookup";

    @Autowired
    MockMvc mvc; // sends fake HTTP requests to the app, without starting a real server

    @Test
    void noToken() throws Exception {
        mvc.perform(get(LOOKUP))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void validTokenWithoutTheScope() throws Exception {
        // jwt() = a fake token that Spring treats as already checked
        mvc.perform(get(LOOKUP).with(jwt()))
                .andExpect(status().isForbidden());
    }

    @Test
    void validTokenWithTheScope() throws Exception {
        mvc.perform(get(LOOKUP).with(jwt().authorities(new SimpleGrantedAuthority("SCOPE_tool:customer.read"))))
                .andExpect(status().isOk());
    }
}
