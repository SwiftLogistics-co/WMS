package com.swiftlogistics.wms;

import com.swiftlogistics.wms.config.TestBeansConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ActiveProfiles("test")
@Import(TestBeansConfig.class)
class WmsApplicationTests {

	@Test
	void contextLoads() {
	}

}
