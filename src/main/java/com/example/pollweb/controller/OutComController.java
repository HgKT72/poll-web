package com.example.pollweb.controller;

import com.example.pollweb.model.Fruit;
import com.example.pollweb.model.FruitModel;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/outcome")
public class OutComController extends HttpServlet {

    private final FruitModel fruitModel=new FruitModel();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ArrayList<Fruit> fruitList=fruitModel.getFruitResults();
        req.setAttribute("fruitList",fruitList);

        String fruitIdParam=req.getParameter("fruitId");

        if(fruitIdParam!=null){
            int fruitId=Integer.parseInt(fruitIdParam);
            Fruit selectedFruit=fruitModel.getFruitById(fruitId);
            req.setAttribute("selectedFruit",selectedFruit);
        }
        RequestDispatcher dispatcher = req.getRequestDispatcher("/outcome.jsp");
        dispatcher.forward(req, resp);
    }
}
