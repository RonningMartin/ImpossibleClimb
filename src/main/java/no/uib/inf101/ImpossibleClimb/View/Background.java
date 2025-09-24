package no.uib.inf101.ImpossibleClimb.View;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import no.uib.inf101.ImpossibleClimb.Inf101Graphics;
import no.uib.inf101.ImpossibleClimb.Game.GamePanel;
import no.uib.inf101.ImpossibleClimb.Interfaces.View.BackGroundInterface;

public class Background implements BackGroundInterface{
  
  private BufferedImage image;
  public boolean collision = false;
  
  public Background(GamePanel gamePanel) {
    
    getBackgroundImage();
  }
  
  private void getBackgroundImage() {
    
    image = Inf101Graphics.loadImageFromResources("/Blocks/background/Sky1.png");
    
  }
  @Override
  public void drawBackground(Graphics2D g2) {
    
    // Calculate the number of columns and rows needed to fill the screen.
    int cols = GamePanel.SCREENWIDTH / GamePanel.TILESIZE;
    int rows = GamePanel.SCREENHEIGHT / GamePanel.TILESIZE;
    
    // Iterate through rows and columns to draw the background.
    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        int x = col * GamePanel.TILESIZE;
        int y = row * GamePanel.TILESIZE;
        
        // Draw the background at the calculated coordinates.
        g2.drawImage(image, x, y, GamePanel.TILESIZE, GamePanel.TILESIZE, null);
      }
    }
  }
}
