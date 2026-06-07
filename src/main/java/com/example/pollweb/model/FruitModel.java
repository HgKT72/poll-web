package com.example.pollweb.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class FruitModel {

    //투표 결과용( 표를 받은순서대로 정렬)
    public ArrayList<Fruit> getFruitResults(){
        ArrayList<Fruit> fruitList=new ArrayList<>();

        String sql =
                "SELECT " +
                        "fruit_id, " +
                        "name, " +
                        "vote_count, " +
                        "ROUND(vote_count * 100.0 / (SELECT SUM(vote_count) FROM fruit_poll), 2) AS rate " +
                        "FROM fruit_poll " +
                        "ORDER BY rate DESC";


        try(
                Connection conn=DBUtil.getConnection();
                PreparedStatement pstmt=conn.prepareStatement(sql);
                ResultSet rs=pstmt.executeQuery();
        ){
            while(rs.next()){
                Fruit fruit=new Fruit();

                fruit.setFruitId(rs.getInt("fruit_id"));
                fruit.setName(rs.getString("name"));
                fruit.setVoteCount(rs.getInt("vote_count"));
                fruit.setRate(rs.getDouble("rate"));

                fruitList.add(fruit);
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return fruitList;
    }

    //투표 화면용(fruitId로 정렬)
    public ArrayList<Fruit> getFruitListForVote() {
        ArrayList<Fruit> fruitList = new ArrayList<>();

        String sql =
                "SELECT " +
                        "fruit_id, " +
                        "name, " +
                        "vote_count " +
                        "FROM fruit_poll " +
                        "ORDER BY fruit_id ASC";

        try (
                Connection conn = DBUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()
        ) {
            while (rs.next()) {
                Fruit fruit = new Fruit();

                fruit.setFruitId(rs.getInt("fruit_id"));
                fruit.setName(rs.getString("name"));
                fruit.setVoteCount(rs.getInt("vote_count"));

                fruitList.add(fruit);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return fruitList;
    }

    public void addVote(int fruitId){
        String sql =
                "UPDATE fruit_poll " +
                        "SET vote_count = vote_count + 1 " +
                        "WHERE fruit_id = ?";


        try (
                Connection conn = DBUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)
        ) {
            pstmt.setInt(1, fruitId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public Fruit getFruitById(int fruitId){
        Fruit fruit=null;

        String sql =
                "SELECT fruit_id, name, vote_count " +
                        "FROM fruit_poll " +
                        "WHERE fruit_id = ?";

        try(
                Connection conn=DBUtil.getConnection();
                PreparedStatement pstmt=conn.prepareStatement(sql);
        ){
            pstmt.setInt(1,fruitId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    fruit = new Fruit();
                    fruit.setFruitId(rs.getInt("fruit_id"));
                    fruit.setName(rs.getString("name"));
                    fruit.setVoteCount(rs.getInt("vote_count"));
                }
            }catch(SQLException e){
                e.printStackTrace();
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return fruit;
    }
}
