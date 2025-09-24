package no.uib.inf101.ImpossibleClimb.View;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import no.uib.inf101.ImpossibleClimb.Inf101Graphics;
import no.uib.inf101.ImpossibleClimb.Game.GamePanel;
import no.uib.inf101.ImpossibleClimb.Game.GameState;

public class TitleScreen {
  
  GamePanel gamePanel;
  BufferedImage background;

  public TitleScreen(GamePanel gamePanel) {

    this.gamePanel = gamePanel;

   background = Inf101Graphics.loadImageFromResources("/Titlescreen/hello.png");
    
   
  }

  public void drawTitleScreen(Graphics2D g2) {

    if (gamePanel.gameState == GameState.WELCOME_SCREEN) {
      
      g2.drawImage(background, 0, 0, GamePanel.SCREENWIDTH, GamePanel.SCREENHEIGHT, null);
      
    }
  }
}
