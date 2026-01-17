package com.netbankingapp.netbanking.controller;

import com.netbankingapp.netbanking.entity.Transaction;
import com.netbankingapp.netbanking.service.ReportService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin
public class ReportController {

    @Autowired
    private ReportService service;

    @GetMapping("/monthly")
    public List<Transaction> monthly(
            @RequestParam int year,
            @RequestParam int month) {
        return service.monthly(year, month);
    }

    @GetMapping("/high-value")
    public List<Transaction> highValue() {
        return service.highValue();
    }

    @GetMapping("/monthly/csv")
    public void csv(
            @RequestParam int year,
            @RequestParam int month,
            HttpServletResponse response) throws IOException {

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=report.csv");

        PrintWriter writer = null;
        try {
            writer = response.getWriter();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        writer.println("ID,Amount,Type,Date");

        for (Transaction t : service.monthly(year, month)) {
            writer.println(
                    t.getId() + "," +
                            t.getAmount() + "," +
                            t.getType() + "," +
                            t.getTransactionDate()
            );
        }
    }
}
