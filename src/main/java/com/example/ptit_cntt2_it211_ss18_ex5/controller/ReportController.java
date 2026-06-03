package com.example.ptit_cntt2_it211_ss18_ex5.controller;

import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.RevenueReportResponse;
import com.example.ptit_cntt2_it211_ss18_ex5.Service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // Xem báo cáo doanh thu (Chỉ duy nhất quyền tối cao ADMIN được phép gọi API này)
    // Client truyền query parameter: ?type=day hoặc ?type=month hoặc ?type=year
    @GetMapping("/revenue")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<RevenueReportResponse>> getRevenueReport(@RequestParam(defaultValue = "month") String type) {
        List<RevenueReportResponse> report = reportService.getRevenueReport(type);
        return ResponseEntity.ok(report);
    }
}
