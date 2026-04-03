package org.exercises.java.ciclabile;

public class Ciclabile {
    private int currIndex = 0;
    private int[] arr;
    public Ciclabile(int[] arr){
        this.arr = arr;
    }

    public int getElementoSuccessivo(){
        currIndex++;
        return arr[currIndex-1];
    }

    public boolean hasAncoraElementi(){
        return currIndex < arr.length;
    }
}
