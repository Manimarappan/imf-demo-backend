package com.example.action;

import com.opensymphony.xwork2.ActionSupport;
import com.example.dao.UserDAO;
import com.example.model.User;
import java.util.*;
import com.google.gson.Gson;
import java.io.PrintWriter;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts2.ServletActionContext;

public class UserAction extends ActionSupport {
    public String execute() {
        try {
            UserDAO dao = new UserDAO();
            List<User> users = dao.getAllUsers();

            Gson gson = new Gson();
            String json = gson.toJson(users);

            HttpServletResponse res = ServletActionContext.getResponse();
            res.setContentType("application/json; charset=UTF-8");
            PrintWriter out = res.getWriter();
            out.print(json);
            out.flush();
        } catch(Exception e) {
            e.printStackTrace();
            try {
                HttpServletResponse res = ServletActionContext.getResponse();
                res.setStatus(500);
                res.setContentType("application/json; charset=UTF-8");
                PrintWriter out = res.getWriter();
                out.print(new Gson().toJson(Collections.singletonMap("error", e.getMessage())));
                out.flush();
            } catch(Exception ex) { ex.printStackTrace(); }
        }
        return null; // response already written
    }
}
