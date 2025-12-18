package common.enums;



import com.example.common.enums.ActivityStatusEnum;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ActivityStatusEnumTest {

    @Test
    void testEnumValues() {
        assertEquals("未开始", ActivityStatusEnum.NOT_START.getValue());
        assertEquals("已结束", ActivityStatusEnum.IS_END.getValue());
        assertEquals("未报名", ActivityStatusEnum.NOT_SIGN.getValue());
        assertEquals("已报名", ActivityStatusEnum.IS_SIGN.getValue());
    }

    @Test
    void testEnumNameConsistency() {
        assertEquals("NOT_START", ActivityStatusEnum.NOT_START.name());
        assertEquals("IS_END", ActivityStatusEnum.IS_END.name());
        assertEquals("NOT_SIGN", ActivityStatusEnum.NOT_SIGN.name());
        assertEquals("IS_SIGN", ActivityStatusEnum.IS_SIGN.name());
    }

    @Test
    void testAllEnumsAreCovered() {
        ActivityStatusEnum[] values = ActivityStatusEnum.values();
        assertNotNull(values);
        assertEquals(4, values.length);
    }
}
