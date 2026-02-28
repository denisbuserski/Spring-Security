package com.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SpringSecuritySessionDemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	// No @WithMockUser - not logged in at all - 401
	void getAllUsers_noAuth_returns401() throws Exception {
		mockMvc.perform(get("/api/users"))
				.andExpect(status().isUnauthorized());
	}

	@Test
	@WithMockUser(username = "john", roles = {"BASIC_USER"})
	// @WithMockUser with wrong role - logged in but no permission - 403
	void getAllUsers_basicUser_returns403() throws Exception {
		mockMvc.perform(get("/api/v1/users/get-all"))
				.andExpect(status().isForbidden());
	}

	@Test
	@WithMockUser(username = "admin", roles = {"ADMIN"}) // Should not have 'ROLE_' prefix
	// @WithMockUser(username = "admin", authorities = {"ROLE_ADMIN"}) // Should have 'ROLE_' prefix
	void securedEndpoint_admin_returns200() throws Exception {
		mockMvc.perform(get("/api/v1/users/secured"))
				.andExpect(status().isOk());
	}

}
