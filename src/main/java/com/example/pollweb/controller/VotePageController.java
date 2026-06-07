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


@WebServlet("/vote-page")
public class VotePageController extends HttpServlet {
    private final FruitModel fruitModel=new FruitModel();


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ArrayList<Fruit> fruitList=fruitModel.getFruitListForVote();
        req.setAttribute("fruitList",fruitList);


        RequestDispatcher dispatcher = req.getRequestDispatcher("/vote.jsp");
        dispatcher.forward(req, resp);
    }
}
