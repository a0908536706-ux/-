/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mis.javafxtemperature;

/**
 *
 * @author Rou
 */
public class Temperature {
    private int c;

    public Temperature()
    {
    }
    //建構子Constructor 初始化  初值需要在此被設定!!!
    public Temperature(  int c )
    {
        this.c = c;
    }
    public void info() {
        System.out.println("攝氏溫度" + c);
        System.out.println("華氏溫度:" + getTemperature());
        System.out.println("Body feeling: " + feel());
    }
    
    public String feel() {
        String feel;
        //suggest
        if (c < 15) {
            feel = "冷";
        } 
        else if (c <=27) {
            feel = "舒適";
        } else {
            feel = "熱";
        } 
        return feel;
    }

    public double getTemperature() {
        return c*9/5.0+32;
    }

    public void setc(int c) {
        this.c = c;
    }


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
