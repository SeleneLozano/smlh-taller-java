package mx.taller.cuentas_api;

import mx.taller.cuentas.service.NumeroCuentaService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CuentasApiApplicationTests {

	@Autowired
	private NumeroCuentaService numeroCuentaService;

	@Test
	void numeroCuentaServiceGeneratesSequentialValues() {
		Assertions.assertEquals("1000000001", numeroCuentaService.siguiente());
		Assertions.assertEquals("1000000002", numeroCuentaService.siguiente());
	}

}
