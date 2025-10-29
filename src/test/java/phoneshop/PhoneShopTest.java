/*
 * Project and Training 1 - Computer Science, Berner Fachhochschule
 */

package phoneshop;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

//CHECKSTYLE:OFF MagicNumber
class PhoneShopTest {

	PhoneShop shop = new PhoneShop("Jim Smith");

	@Test
	void testGetOwner() {
		assertEquals("Jim Smith", shop.getOwner());
	}

	@Test
	void testGetPhonesNOK() {
		String res = shop.sellPhone();
		assertEquals(res, "NOK");
	}

	@Test
	void testGetPhones() {
		shop.addPhones(10);
		String res = shop.sellPhone();
		assertEquals(shop.getPhoneStock(), 9);
		assertEquals(res, "OK");
	}

	@Test
	void testGetCasesNOK() {
		String res = shop.sellPhoneCase();
		assertEquals(res, "NOK");
	}

	@Test
	void testGetCases() {
		shop.addCases(10);
		String res = shop.sellPhoneCase();
		assertEquals(shop.getPhoneCaseStock(), 9);
		assertEquals(res, "OK");
	}


}
