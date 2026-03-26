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
import java.awt.Color;

public class ScoreLabelName extends JLabel
{
    boolean hatAufschlag;
    
    public ScoreLabelName(String name, boolean defaultHatAufschlag)
    {
        this.setHorizontalAlignment(JLabel.CENTER);
        this.setText(name);
        this.hatAufschlag = defaultHatAufschlag;
    }
    
    public void SetMarkiereAufschlag(boolean hat)
    {
        Color col = hat ? new Color(178, 252, 132) : new Color(255, 255, 255);
        
        this.setBackground(col);
    }
}
