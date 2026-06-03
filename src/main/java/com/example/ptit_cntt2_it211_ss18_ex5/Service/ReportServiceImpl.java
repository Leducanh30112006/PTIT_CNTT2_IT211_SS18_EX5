package com.example.ptit_cntt2_it211_ss18_ex5.Service;

import com.example.ptit_cntt2_it211_ss18_ex5.model.dto.RevenueReportResponse;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<RevenueReportResponse> getRevenueReport(String type) {
        String jpql = "";
        
        // Tạo query động theo JPQL tùy vào loại tham số thời gian truyền lên
        switch (type.toLowerCase()) {
            case "day":
                jpql = "SELECT new com.example.ptit_cntt2_it211_ss18_ex5.model.dto.RevenueReportResponse(" +
                       "FUNCTION('DATE_FORMAT', o.createdDate, '%Y-%m-%d'), COUNT(o), SUM(o.totalMoney)) " +
                       "FROM Order o WHERE o.status = 'COMPLETED' " +
                       "GROUP BY FUNCTION('DATE_FORMAT', o.createdDate, '%Y-%m-%d') " +
                       "ORDER BY FUNCTION('DATE_FORMAT', o.createdDate, '%Y-%m-%d') DESC";
                break;
            case "year":
                jpql = "SELECT new com.example.ptit_cntt2_it211_ss18_ex5.model.dto.RevenueReportResponse(" +
                       "FUNCTION('YEAR', o.createdDate), COUNT(o), SUM(o.totalMoney)) " +
                       "FROM Order o WHERE o.status = 'COMPLETED' " +
                       "GROUP BY FUNCTION('YEAR', o.createdDate) " +
                       "ORDER BY FUNCTION('YEAR', o.createdDate) DESC";
                break;
            case "month":
            default:
                jpql = "SELECT new com.example.ptit_cntt2_it211_ss18_ex5.model.dto.RevenueReportResponse(" +
                       "FUNCTION('DATE_FORMAT', o.createdDate, '%Y-%m'), COUNT(o), SUM(o.totalMoney)) " +
                       "FROM Order o WHERE o.status = 'COMPLETED' " +
                       "GROUP BY FUNCTION('DATE_FORMAT', o.createdDate, '%Y-%m') " +
                       "ORDER BY FUNCTION('DATE_FORMAT', o.createdDate, '%Y-%m') DESC";
                break;
        }

        TypedQuery<RevenueReportResponse> query = entityManager.createQuery(jpql, RevenueReportResponse.class);
        return query.getResultList();
    }
}
