package com.calculator;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

@WebServlet("/calculate")
public class CalculatorServlet extends HttpServlet {
    
    private Gson gson = new Gson();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", false);
        result.put("error", "Use POST method for calculations");
        
        PrintWriter out = response.getWriter();
        out.print(gson.toJson(result));
        out.flush();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        Map<String, Object> result = new HashMap<>();
        
        try {
            String num1Str = request.getParameter("num1");
            String num2Str = request.getParameter("num2");
            String operation = request.getParameter("operation");
            
            // Validate parameters
            if (num1Str == null || num1Str.trim().isEmpty()) {
                throw new IllegalArgumentException("First number is required");
            }
            if (operation == null || operation.trim().isEmpty()) {
                throw new IllegalArgumentException("Operation is required");
            }
            
            double num1 = Double.parseDouble(num1Str.trim());
            double num2 = 0;
            
            if (!"sqrt".equals(operation)) {
                if (num2Str == null || num2Str.trim().isEmpty()) {
                    throw new IllegalArgumentException("Second number is required");
                }
                num2 = Double.parseDouble(num2Str.trim());
            }
            
            double calculationResult = performCalculation(num1, num2, operation);
            
            result.put("success", true);
            result.put("result", calculationResult);
            
        } catch (NumberFormatException e) {
            result.put("success", false);
            result.put("error", "Invalid number format");
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }
        
        PrintWriter out = response.getWriter();
        out.print(gson.toJson(result));
        out.flush();
    }
    
    private double performCalculation(double num1, double num2, String operation) {
        switch (operation) {
            case "add": return num1 + num2;
            case "subtract": return num1 - num2;
            case "multiply": return num1 * num2;
            case "divide":
                if (num2 == 0) throw new ArithmeticException("Cannot divide by zero");
                return num1 / num2;
            case "power": return Math.pow(num1, num2);
            case "sqrt":
                if (num1 < 0) throw new ArithmeticException("Cannot calculate square root of negative number");
                return Math.sqrt(num1);
            case "percentage": return (num1 * num2) / 100;
            default: throw new IllegalArgumentException("Unknown operation");
        }
    }
}
