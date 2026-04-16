package com.demo4_13.mybatiasplus.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserOrderVO {
    private Long userId;
    private String userName;
    private Integer userAge;
    private String userEmail;
    private List<OrderInfo> orders;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderInfo {
        private Long orderId;
        private String orderNo;
        private String productName;
        private BigDecimal amount;
        private Integer status;
        private String statusText;
    }
}
