package scoreboardzusammenstellen;

 

import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;
/**
 *
 * @author
 */
public class ScoreBoard extends JFrame {

    //vier Instanzen von Auszeitbutton erstellen
    private TimeOutButton team1_button1 = new TimeOutButton("team1_1");
    private TimeOutButton team1_button2 = new TimeOutButton("team1_2");
    private TimeOutButton team2_button1 = new TimeOutButton("team2_1");
    private TimeOutButton team2_button2 = new TimeOutButton("team2_2");
    
    private TimeOutButton[] buttons={team1_button1, team2_button1, team1_button2, team2_button2};
    
    String[] team_names = {"Team 1", "Team 2"};
    
    private TimeOutLabel team_1=new TimeOutLabel(team_names[0], SwingConstants.CENTER);
    private TimeOutLabel team_2=new TimeOutLabel(team_names[1], SwingConstants.CENTER);
    
    private TimeOutLabel[] labels={team_1, team_2};
    
    private AddScoreListener scoreEingabe;
    /**
     * Im Konstruktor wird eine Anzeigetafel im Borderlayout erstellt. Das
     * bedeutet, dass das Board Kopf- und Fussbereich hat und dazwischen drei
     * Hauptbereiche nebeneinander. Jeder dieser Hauptbereiche wird mit einem
     * eigenen Panel und einem eigenen Layout erstellt. Die Teamnamen werden als
     * Parameter übergeben und an mehreren Stellen der Tafel benutzt.
     */
    public ScoreBoard()
    {
        super.setTitle("Volleyball-Anzeigetafel");

       
        /*NEU ###################################*/
        /* Das innere des Fensters, das JPanel "board" wird durch das
         * BorderLayout in fuenf Bereiche geteilt. 
         * Jeder dieser Bereich kann wieder ein eigenes JPanel mit Elementen
         * darauf enthalten. Das passiert hier mit dem linken Bereich.
         * Die anderen vier werden erstmal mit JButton als Platzhalter
         * gefuellt.
         */
        JPanel board = new JPanel();
        BorderLayout gesamtVerteilung = new BorderLayout();
        board.setLayout(gesamtVerteilung);
        
        // der Punkte Label
        PointLabel pointPanel = new PointLabel(team_names[0], team_names[1]);
        board.add(pointPanel, BorderLayout.CENTER);
        
        // die Eingabe
        scoreEingabe = new AddScoreListener();
        board.add(scoreEingabe, BorderLayout.PAGE_END);
        
        // Die vier JButton sind Platzhalter
        JButton oben = new JButton("oben");
        board.add(oben, BorderLayout.PAGE_START);
        JButton rechts = new JButton("rechts");
        board.add(rechts, BorderLayout.LINE_END);    
        /*NEU Ende###################################*/
        
        //Auszeitfenster
        GridLayout myLayout = new GridLayout(4, 2);
        JPanel timeOutPanel = new JPanel(myLayout);
        /*NEU*/
        timeOutPanel.setPreferredSize(new Dimension(300, 300));
        
        /*NEU*/
        JLabel textStart = new JLabel("Ausz",JLabel.RIGHT);
        textStart.setFont(textStart.getFont().deriveFont(22f));
        JLabel textEnd = new JLabel("eiten",JLabel.LEFT);
        textEnd.setFont(textStart.getFont().deriveFont(22f));
        
        timeOutPanel.add(textStart);
        timeOutPanel.add(textEnd);
 
        //Für beide Team Label
        //Dem Panel die Komponenten hinzufügen
        timeOutPanel.add(this.labels[0]);
        timeOutPanel.add(this.labels[1]);

        //Alle vier Auszeitknöpfe dem JPanel hinzufügen
        for(int i=0;i<this.buttons.length;i++){
              timeOutPanel.add(this.buttons[i]);
        }
      
        // Zusammensetzen:
        // erst auszeitTafel im linken Teil vom Board platzieren:
        board.add(timeOutPanel, BorderLayout.LINE_START);
        // dann das Board auf den JFrame legen:
        this.add(board);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Position und Groesse festlegen
        this.setLocation(00, 50);
        this.setSize(1000, 600);
        this.setVisible(true);
        
        // Solange keinen Satz entschieden ist läuft die Schleife weiter…
        while (!hatSatz(pointPanel.getScore(0), pointPanel.getScore(1)))
        {
            String txt = scoreEingabe.getText();
            System.out.println(txt);
            if (!txt.equals(""))
            {
                txt = txt.replace(" ", "");
                    
                if (txt.equals("1") || txt.equals("2"))
                {                    
                    int ind = Integer.parseInt(txt) - 1;
                    
                    pointPanel.addScore(ind);
                    
                    scoreEingabe.setText("");
                }
            }
        }
    }
    
    public TimeOutButton[] getButtons()
    {
        return this.buttons;  
    }
    
    public TimeOutLabel[] getLabels()
    {
        return this.labels;  
    }  
    
    private static boolean hatSatz(byte score0, byte score1)
    {
        if (score0 >= 25 || score1 >= 25)
        {
            return Math.abs(score0 - score1) >= 2;
        }
        return false;
    } 
 }
