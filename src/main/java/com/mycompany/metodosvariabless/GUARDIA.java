/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.metodosvariabless;

/**
 *
 * @author zunig
 */
public class GUARDIA {

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Prisionero getPrisionero() {
        return prisioner;
    }

    public void setPrisioner(Prisionero prisionero) {
        this.prisioner = prisioner;
    }

    public Cell getCell() {
        return cell;
    }

    public void setCell(Cell cell) {
        this.cell = cell;
    }
    private String name;
    private int age;
    private Prisionero prisioner;
    private Cell cell;
    
}