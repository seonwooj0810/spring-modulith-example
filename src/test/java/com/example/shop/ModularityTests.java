package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

/**
 * 모듈 경계 위반(내부 구현 참조, 순환 의존)이 있으면 빌드가 실패한다.
 */
class ModularityTests {

	ApplicationModules modules = ApplicationModules.of(ShopApplication.class);

	@Test
	void verifyModularity() {
		modules.verify();
	}

	@Test
	void writeDocumentation() {
		new Documenter(modules)
			.writeModulesAsPlantUml()
			.writeIndividualModulesAsPlantUml()
			.writeModuleCanvases();
	}
}
