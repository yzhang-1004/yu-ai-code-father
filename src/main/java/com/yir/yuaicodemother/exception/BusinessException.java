package com.yir.yuaicodemother.exception;

import lombok.Getter;

/**
 * 自定义业务异常类，继承自RuntimeException
 * 使用@Getter注解自动生成getter方法
 */
@Getter
public class BusinessException extends RuntimeException {

    /**
     * 错误码，使用final修饰确保不可变性
     */
    private final int code;

    /**
     * 构造方法1：通过错误码和自定义消息创建异常
     * @param code 错误码
     * @param message 异常消息
     */
    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 构造方法2：通过错误码枚举创建异常，使用枚举中的消息
     * @param errorCode 错误码枚举
     */
    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }

    /**
     * 构造方法3：通过错误码枚举和自定义消息创建异常
     * @param errorCode 错误码枚举
     * @param message 自定义异常消息
     */
    public BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.getCode();
    }
}
