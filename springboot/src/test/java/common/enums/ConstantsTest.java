package common.enums;



import com.example.common.Constants;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConstantsTest {

    @Test
    void testTokenConstantValue() {
        assertEquals("token", Constants.TOKEN);
    }

    @Test
    void testUserDefaultPasswordConstantValue() {
        assertEquals("123", Constants.USER_DEFAULT_PASSWORD);
    }
}

