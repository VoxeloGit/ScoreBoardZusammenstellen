/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package scoreboardzusammenstellen;

/**
 *
 * @author Schüler GuT
 */

import java.awt.GridLayout;
import javax.swing.JPanel;



public class PointLabel extends JPanel
{
    ScoreLabelName[] score_label_names = new ScoreLabelName[2];
    ScoreLabel[] score_label = new ScoreLabel[2];
    public PointLabel(String t0, String t1)
    {
        String[] names = {t0, t1};
        score_label_names = new ScoreLabelName[2];
        score_label = new ScoreLabel[2];
        
        for (byte i = 0; i < score_label_names.length; i++)
        {
            score_label_names[i] = new ScoreLabelName(names[i], false);
            this.add(score_label_names[i]);
        }
        
        for (byte i = 0; i < score_label.length; i++)
        {
            score_label[i] = new ScoreLabel();
            this.add(score_label[i]);
        }
        
        super.setLayout(new GridLayout(2, 2));
    }
    
    public void addScore(int index)
    {
        if (index < score_label.length)
        {
            score_label[index].AddScore();
        }
    }
    
    public byte getScore(int index)
    {
        if (index < score_label.length)
        {
            return score_label[index].GetScore();
        }
        return -1;
    }
}
