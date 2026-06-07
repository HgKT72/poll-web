package com.example.pollweb.controller;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/home")
public class HomeController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        //dispatcher를 통해 /home 요청이 들어오면 index.jsp로 요청을 넘김(컨트롤러 열할)
        RequestDispatcher dispatcher=req.getRequestDispatcher("/index.jsp");
        dispatcher.forward(req,resp);
    }
}