package org.example.ui;

import org.example.dao.WeatherDaoRepository;
import org.example.model.WeatherRepository;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;

public class WeatherUI extends JFrame {
    private JButton jbPositive;
    private JLabel jlQuestion;
    private JLabel jlMessage;
    private JTextField jtfAnswer;
    private JProgressBar progressBar;
    private WeatherDaoRepository weatherDaoRepository = new WeatherDaoRepository();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public WeatherUI() throws Exception {
        //Appel du constructeur parent
        super("Weather");

        //construct components
        jbPositive = new JButton("Chercher");
        jlQuestion = new JLabel("Donne une ville : ");
        jtfAnswer = new JTextField(5);
        jlMessage = new JLabel("Ici pour écrire un message");
        progressBar = new JProgressBar();
        progressBar.setVisible(false);
        progressBar.setIndeterminate(true);


        //Conteneur
        JPanel pannel = new JPanel();
        pannel.setPreferredSize(new Dimension(408, 211));
        pannel.setLayout(null);

        //add components
        pannel.add(jbPositive);
        pannel.add(jlQuestion);
        pannel.add(jtfAnswer);
        pannel.add(jlMessage);
        pannel.add(progressBar);

        //set component bounds (only needed by Absolute Positioning)
        jbPositive.setBounds(285, 155, 95, 35);
        jlQuestion.setBounds(25, 15, 410, 70);
        jtfAnswer.setBounds(25, 80, 355, 30);
        jlMessage.setBounds(25, 110, 355, 90);
        progressBar.setBounds(25, 140, 355, 10);

        //Travail Sur la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().add(pannel);
        pack();
        setVisible(true);

        //clic
        jbPositive.addActionListener(e -> {
            progressBar.setVisible(true);
            new Thread(() -> {
                try {
                    var resNow = WeatherRepository.loadWeather(jtfAnswer.getText());
                    var oldRes = weatherDaoRepository.getWeatherByCityName(jtfAnswer.getText());

                    StringBuilder message = new StringBuilder("<html>Il fait " + resNow.getMain().getTemp() + "° à " + resNow.getName() + " avec un vent de " + resNow.getWind().getSpeed() + "km/h");
                    for (var w : oldRes) {
                        message.append(dateFormat.format(w.getDate())).append(" : ").append(w.getTemp()).append("° et ").append(w.getWind()).append("km/h de vent").append("<br>");
                    }
                    message.append("</html>");
                    jlMessage.setText(message.toString());

                    weatherDaoRepository.insertData(resNow);

                } catch (Exception ex) {
                    ex.printStackTrace();
                    jlMessage.setText(ex.getMessage());
                }
                progressBar.setVisible(false);
            }).start();
            //clic sur le bouton positif
            jlMessage.setText("...");
        });
    }

    public static void main(String[] args) throws Exception {
        WeatherUI popup = new WeatherUI();
    }
}