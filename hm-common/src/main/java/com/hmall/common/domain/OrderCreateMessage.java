package com.hmall.common.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreateMessage {
    /**
     * 当前登录用户id
     */
    private Long userId;

    /**
     * 下单的商品id集合
     */
    private Collection<Long> itemIds;
}
