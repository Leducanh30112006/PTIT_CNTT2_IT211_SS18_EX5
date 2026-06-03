package com.example.ptit_cntt2_it211_ss18_ex5.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class RevenueReportResponse {
    private String timePeriod;   // Khoảng thời gian (Ngày, Tháng, hoặc Năm)
    private Long totalOrders;    // Tổng số đơn hàng thành công
    private BigDecimal revenue;  // Tổng doanh thu tương ứng
}