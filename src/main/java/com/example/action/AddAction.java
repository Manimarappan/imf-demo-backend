package com.example.action;

import com.opensymphony.xwork2.ActionSupport;
import com.google.gson.Gson;
import org.apache.struts2.ServletActionContext;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.Collections;

public class AddAction extends ActionSupport {
    public String execute() {
        try {
            // Get request
            HttpServletRequest req = ServletActionContext.getRequest();
            int num1 = Integer.parseInt(req.getParameter("num1"));
            int num2 = Integer.parseInt(req.getParameter("num2"));

            int sum = num1 + num2;

            // Prepare JSON
            String json = new Gson().toJson(Collections.singletonMap("sum", sum));

            // Send response
            HttpServletResponse res = ServletActionContext.getResponse();
            res.setContentType("application/json; charset=UTF-8");
            PrintWriter out = res.getWriter();
            out.print(json);
            out.flush();
        } catch (Exception e) {
            e.printStackTrace();
            try {
                HttpServletResponse res = ServletActionContext.getResponse();
                res.setStatus(500);
                res.setContentType("application/json; charset=UTF-8");
                PrintWriter out = res.getWriter();
                out.print(new Gson().toJson(Collections.singletonMap("error", e.getMessage())));
                out.flush();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return null; // response already written
    }
}
