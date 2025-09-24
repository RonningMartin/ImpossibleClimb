package no.uib.inf101.ImpossibleClimb.Items;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import no.uib.inf101.ImpossibleClimb.Game.GamePanel;

public class gameItem {
  
  public BufferedImage image;
  public String name;
  public boolean collision = false;
  public static int MARGIN = 32;
  public int worldX;
  public int worldY;
  public Rectangle solidArea = new Rectangle(0,0,48,48);
  public int solidAreaDefualtX = 0;
  public int solidAreaDefualtY = 0;

  public void drawItem(Graphics2D g2, GamePanel gamePanel) {

    int screenY = worldY + MARGIN - gamePanel.player.worldY + gamePanel.player.screenViewX;
       
        if(name.equals("castle")) {
          g2.drawImage(image, worldX, screenY, GamePanel.TILESIZE*3, GamePanel.TILESIZE*3, null);
        }
        else {
          g2.drawImage(image, worldX, screenY, GamePanel.TILESIZE, GamePanel.TILESIZE, null);
        }      
  }
}


