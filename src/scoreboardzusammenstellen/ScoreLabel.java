/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package scoreboardzusammenstellen;

/**
 *
 * @author schaperdan18
 */

import javax.swing.JLabel;

public class ScoreLabel extends JLabel
{
    byte score = 0;
    
    public ScoreLabel()
    {
        super.setHorizontalAlignment(JLabel.CENTER);
        UpdateText(score);
    }
    
    public void SetScore(byte score)
    {
        this.score = score;
        UpdateText(score);
    }
    
    public void AddScore()
    {
        score++;
        UpdateText(score);
    }
    
    private void UpdateText(byte score)
    {
        this.setText("" + score);
    }
    
    public byte GetScore()
    {
        return score;
    }
}
