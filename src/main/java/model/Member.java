/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author yousef amen
 */

public class Member extends User {

    public Member(int id, String name) {
        super(id, name);
    }

    @Override
    public void showRole() {
        System.out.println("I am Member");
    }
}