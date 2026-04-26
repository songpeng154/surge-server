package com.surge.server.infra.translation.enums;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum TranslationType {
    // 字典翻译
    DICT,
    // 用户id转用户名
    USER_ID_TO_NAME,
    // 组织机构id转组织机构名
    ORG_ID_TO_NAME;
}
