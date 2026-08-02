package swing.puissance4.Archive;

import java.awt.Graphics;

import javax.swing.JPanel;

public class PanneauPuissance4 extends JPanel {
    private int xScreenSize;
    private int yScreenSize;
    private int xScreenSizePortion;
    private int xScreenSizePortionOffset;
    private int yScreenSizePortion;
    private int yScreenSizePortionOffSet;


    public PanneauPuissance4() {
        
    }

    @Override
    public void paintComponent(Graphics g) {
        xScreenSize = this.getWidth();
        yScreenSize = this.getHeight();
        xScreenSizePortion = xScreenSize/7;
        xScreenSizePortionOffset = xScreenSizePortion / 4;
        yScreenSizePortion = yScreenSize/6;
        yScreenSizePortionOffSet = yScreenSizePortion / 4;
        
        System.out.println("xScreenSize = " + xScreenSize);
        System.out.println("yScreenSize = " + yScreenSize);
        for(int i = 0; i < 7; i++){
            for(int j = 0; j < 6; j++){
                g.fillOval(xScreenSizePortionOffset + xScreenSizePortion*i, yScreenSizePortionOffSet + yScreenSizePortion*j, xScreenSizePortion/2, yScreenSizePortion/2);
                //g.fillOval((xScreenSizePortion/4) + (i*xScreenSizePortionOffset), (yScreenSizePortion/4) + (j*yScreenSizePortionOffSet), 75, 75);
            }
        }
    }
}
