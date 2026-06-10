package com.sudoworx.finance_ai_advisor;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;

@SpringBootTest
class FinanceAiAdvisorApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void verifiesModulesStructure(){
		ApplicationModules.of(FinanceAiAdvisorApplication.class).verify();
	}
}
