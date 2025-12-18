package common.enums;



import com.example.common.Result;
import com.example.common.enums.ResultCodeEnum;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ResultTest {

    @Test
    void testSuccessWithoutData() {
        Result result = Result.success();

        assertThat(result.getCode()).isEqualTo(ResultCodeEnum.SUCCESS.code);
        assertThat(result.getMsg()).isEqualTo(ResultCodeEnum.SUCCESS.msg);
        assertThat(result.getData()).isNull();
    }

    @Test
    void testSuccessWithData() {
        String testData = "testData";
        Result result = Result.success(testData);

        assertThat(result.getCode()).isEqualTo(ResultCodeEnum.SUCCESS.code);
        assertThat(result.getMsg()).isEqualTo(ResultCodeEnum.SUCCESS.msg);
        assertThat(result.getData()).isEqualTo(testData);
    }

    @Test
    void testErrorWithDefaultMessage() {
        Result result = Result.error();

        assertThat(result.getCode()).isEqualTo(ResultCodeEnum.SYSTEM_ERROR.code);
        assertThat(result.getMsg()).isEqualTo(ResultCodeEnum.SYSTEM_ERROR.msg);
        assertThat(result.getData()).isNull();
    }

    @Test
    void testErrorWithCustomMessage() {
        String customCode = "999";
        String customMsg = "自定义错误";

        Result result = Result.error(customCode, customMsg);

        assertThat(result.getCode()).isEqualTo(customCode);
        assertThat(result.getMsg()).isEqualTo(customMsg);
        assertThat(result.getData()).isNull();
    }

    @Test
    void testErrorWithResultCodeEnum() {
        Result result = Result.error(ResultCodeEnum.TOKEN_INVALID_ERROR);

        assertThat(result.getCode()).isEqualTo(ResultCodeEnum.TOKEN_INVALID_ERROR.code);
        assertThat(result.getMsg()).isEqualTo(ResultCodeEnum.TOKEN_INVALID_ERROR.msg);
        assertThat(result.getData()).isNull();
    }

    @Test
    void testSettersAndGetters() {
        Result result = new Result();

        String code = "200";
        String msg = "Success";
        Object data = new Object();

        result.setCode(code);
        result.setMsg(msg);
        result.setData(data);

        assertThat(result.getCode()).isEqualTo(code);
        assertThat(result.getMsg()).isEqualTo(msg);
        assertThat(result.getData()).isEqualTo(data);
    }
}

