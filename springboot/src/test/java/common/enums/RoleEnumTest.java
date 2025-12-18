package common.enums;



import com.example.common.enums.RoleEnum;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RoleEnumTest {

    @Test
    void testAdminEnumValue() {
        assertEquals("ADMIN", RoleEnum.ADMIN.name());
    }

    @Test
    void testUserEnumValue() {
        assertEquals("USER", RoleEnum.USER.name());
    }

    @Test
    void testAllEnumsAreCovered() {
        RoleEnum[] values = RoleEnum.values();
        assertNotNull(values);
        assertEquals(2, values.length);
    }
}

