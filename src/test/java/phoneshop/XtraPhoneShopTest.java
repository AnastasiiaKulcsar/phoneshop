/*
 * Project and Training 1 - Computer Science, Berner Fachhochschule
 */

package phoneshop;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

//CHECKSTYLE:OFF MagicNumber
class XtraPhoneShopTest {

    @Test
    void testSetters() {
        assertThrows(NoSuchMethodException.class, () ->
                        PhoneShop.class.getMethod("setOwner", String.class)
                , "Class PhoneShop shouldn't have a public method " + "setOwner(int i)");

        assertThrows(NoSuchMethodException.class, () ->
                        PhoneShop.class.getMethod("setPhoneStock", int.class)
                , "Class PhoneShop shouldn't have a public method " + "setPhoneStock(int i)");

        assertThrows(NoSuchMethodException.class, () ->
                        PhoneShop.class.getMethod("setPhoneCaseStock", int.class)
                , "Class PhoneShop shouldn't have a public method " + "setPhoneCaseStock(int i)");

    }

    @Test
    void testAllFieldsPrivate() {
        Field[] fields = PhoneShop.class.getDeclaredFields();
        for (Field field : fields) {
            assertTrue(Modifier.isPrivate(field.getModifiers()),
                    "The PhoneShop class should have only private instance variables.");
        }
    }

    @Test
    void testOwnerFinal() {
        Field ownerField = null;
        try {
            ownerField = PhoneShop.class.getDeclaredField("owner");
            assertTrue(Modifier.isFinal(ownerField.getModifiers()),
                    "The instance variable 'owner' should be final.");
        } catch (NoSuchFieldException e) {
            // do nothing
        }
    }

}
