package com.g2rain.member.enums;

import com.g2rain.common.exception.ErrorCode;
import com.g2rain.common.exception.ErrorKind;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 会员模块业务错误码。
 */
@Schema(description = "会员模块错误码枚举")
public enum MemberErrorCode implements ErrorCode {

    @Schema(description = "租户标识无效")
    MEMBER_ORGAN_INVALID("member.40001", ErrorKind.INVALID_ARGUMENT, "租户标识无效"),

    @Schema(description = "企业微信外部联系人标识无效")
    MEMBER_WECHAT_WORK_IDENTITY_INVALID("member.40002", ErrorKind.INVALID_ARGUMENT, "企业微信外部联系人标识无效"),

    @Schema(description = "身份指向的会员不存在")
    MEMBER_IDENTITY_BROKEN("member.40003", ErrorKind.INTERNAL, "身份指向的会员不存在"),

    @Schema(description = "身份与会员租户不一致")
    MEMBER_IDENTITY_ORGAN_MISMATCH("member.40004", ErrorKind.INVALID_ARGUMENT, "身份与会员租户不一致"),

    @Schema(description = "企业微信身份已逻辑删除")
    MEMBER_IDENTITY_DELETED("member.40005", ErrorKind.INVALID_ARGUMENT, "企业微信身份已逻辑删除，需人工恢复"),

    @Schema(description = "会员已冻结")
    MEMBER_FROZEN("member.40006", ErrorKind.INVALID_ARGUMENT, "会员已冻结"),

    @Schema(description = "会员或身份已删除")
    MEMBER_NOT_FOUND("member.40007", ErrorKind.NOT_FOUND, "会员不存在或已删除"),

    @Schema(description = "并发创建后仍无法回查身份")
    MEMBER_IDENTITY_CREATE_CONFLICT("member.40008", ErrorKind.CONFLICT, "会员身份创建冲突，请稍后重试"),

    @Schema(description = "会员会话无权访问该资源")
    MEMBER_ACCESS_DENIED("member.40301", ErrorKind.PERMISSION_DENIED, "无权访问该会员资源");

    private final String code;

    private final ErrorKind kind;

    private final String messageTemplate;

    MemberErrorCode(String code, ErrorKind kind, String messageTemplate) {
        this.code = code;
        this.kind = kind;
        this.messageTemplate = messageTemplate;
    }

    @Override
    public String code() {
        return code;
    }

    @Override
    public ErrorKind kind() {
        return kind;
    }

    @Override
    public String messageTemplate() {
        return messageTemplate;
    }
}
