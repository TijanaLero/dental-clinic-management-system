/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.TitledBorder;
import model.StatistikaPacijent;
import model.StatistikaVrstaUsluge;
import ui.logic.UIController;

/**
 *
 * @author Lero
 */
public class DashboardPanel extends JPanel {
    
    private final UslugeChartPanel chartPanel;
    private final DefaultListModel<String> topPacijentiModel;

    private static final int BROJ_TOP_PACIJENATA = 5;

    public DashboardPanel() {
        setLayout(new java.awt.GridLayout(1, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] mjeseci = {
            "januar", "februar", "mart", "april", "maj", "jun",
            "jul", "avgust", "septembar", "oktobar", "novembar", "decembar"
        };

        int redniBrojMjeseca = LocalDate.now().minusMonths(1).getMonthValue(); 
        String nazivPrethodnogMjeseca = mjeseci[redniBrojMjeseca - 1];
        

        chartPanel = new UslugeChartPanel();
        JPanel leviPanel = new JPanel(new BorderLayout());
        leviPanel.setBorder(new TitledBorder("Pacijenti po vrsti usluge - " + nazivPrethodnogMjeseca));
        leviPanel.add(new JScrollPane(chartPanel), BorderLayout.CENTER);

        topPacijentiModel = new DefaultListModel<>();
        JList<String> listaTop = new JList<>(topPacijentiModel);
        listaTop.setFont(listaTop.getFont().deriveFont(14f));
        JPanel desniPanel = new JPanel(new BorderLayout());
        desniPanel.setBorder(new TitledBorder("Top " + BROJ_TOP_PACIJENATA + " pacijenata po broju usluga"));
        desniPanel.add(new JScrollPane(listaTop), BorderLayout.CENTER);

        add(leviPanel);
        add(desniPanel);

        ucitajPodatke();
    }

   
    public final void ucitajPodatke() {
        try {
            ArrayList<StatistikaVrstaUsluge> usluge = UIController.getInstance().vratiStatistikuUslugaPoMesecu();
            chartPanel.setPodaci(usluge);
        } catch (Exception ex) {
            chartPanel.setPodaci(new ArrayList<StatistikaVrstaUsluge>());
        }

        topPacijentiModel.clear();
        try {
            ArrayList<StatistikaPacijent> topPacijenti = UIController.getInstance().vratiTopPacijente(BROJ_TOP_PACIJENATA);
            if (topPacijenti.isEmpty()) {
                topPacijentiModel.addElement("Nema podataka.");
            } else {
                int rang = 1;
                for (StatistikaPacijent sp : topPacijenti) {
                    topPacijentiModel.addElement(rang + ". " + sp.getImePrezime() + " - " + sp.getBrojUsluga() + " usluga");
                    rang++;
                }
            }
        } catch (Exception ex) {
            topPacijentiModel.addElement("Statistika trenutno nije dostupna.");
        }
    }

    
    private static class UslugeChartPanel extends JPanel {

        private List<StatistikaVrstaUsluge> podaci = new ArrayList<>();

        void setPodaci(List<StatistikaVrstaUsluge> podaci) {
            this.podaci = podaci;
            revalidate();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (podaci == null || podaci.isEmpty()) {
                g2.drawString("Nema izvršenih usluga u protekom mjesecu.", 20, 30);
                return;
            }

            int levaMargina = 170;
            int desnaMargina = 60;
            int gornjaMargina = 20;
            int visinaTrake = 24;
            int razmakTrake = 14;

            int maksBroj = 1;
            for (StatistikaVrstaUsluge s : podaci) {
                maksBroj = Math.max(maksBroj, s.getBrojPacijenata());
            }

            int sirinaGrafika = Math.max(50, getWidth() - levaMargina - desnaMargina);
            int y = gornjaMargina;

            for (StatistikaVrstaUsluge s : podaci) {
                int duzinaTrake = (int) ((double) s.getBrojPacijenata() / maksBroj * sirinaGrafika);
                if (duzinaTrake < 2) {
                    duzinaTrake = 2;
                }

                g2.setColor(new Color(70, 130, 180));
                g2.fillRoundRect(levaMargina, y, duzinaTrake, visinaTrake, 8, 8);

                g2.setColor(Color.DARK_GRAY);
                g2.drawString(s.getNazivUsluge(), 5, y + visinaTrake - 7);
                g2.drawString(String.valueOf(s.getBrojPacijenata()), levaMargina + duzinaTrake + 8, y + visinaTrake - 7);

                y += visinaTrake + razmakTrake;
            }
        }

        @Override
        public Dimension getPreferredSize() {
            int brojTraka = (podaci == null) ? 1 : Math.max(1, podaci.size());
            return new Dimension(420, brojTraka * (24 + 14) + 30);
        }
    }
    
}
