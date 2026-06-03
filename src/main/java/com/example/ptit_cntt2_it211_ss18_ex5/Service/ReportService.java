package com.example.ptit_cntt2_it211_ss18_ex5.Service;

import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.RevenueReportResponse;
import java.util.List;

public interface ReportService {
    List<RevenueReportResponse> getRevenueReport(String type);
}
