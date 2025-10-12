package com.mycompany.busreservation_miniproject;

public class Buses {
    int busno;
    private boolean ac;
    private int capacity;
    Buses(int l,boolean ac,int capacity){
        busno=l;
        this.ac=ac;
        this.capacity=capacity;
    }
    public int getbusno(){
        return busno;
    }

    public int getcapacity(){
            return capacity;
        
    }
    public void setcapacity(int cap){
        capacity=cap;
    }
    public boolean isAc(){
        return ac;
    }
    public void setAc(boolean c){
        ac=c;
    }
    public void dispalybusinfo(){
        System.out.println("busno:\t"+busno+"\t"+"isac:\t"+ac+"\t"+"capacity:\t"+capacity);
}
}
