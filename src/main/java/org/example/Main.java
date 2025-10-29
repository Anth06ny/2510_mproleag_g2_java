package org.example;

import org.example.model.WindBean;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main  {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("01_avant");

        final WindBean windBean = new WindBean();

        Thread thread = new Thread(() -> {
            System.out.println("03_Debut thread");
            windBean.add1Speed();
            try { Thread.sleep(2000);} catch (InterruptedException e) {}
            System.out.println("04_fin thread");
        });

        System.out.println("02_apres" + windBean.getSpeed());
        thread.start();
        windBean.add1Speed();
        System.out.println("03_apres_start" +  windBean.getSpeed());
        thread.join();
        System.out.println("fin");
    }


}