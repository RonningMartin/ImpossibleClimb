package no.uib.inf101.ImpossibleClimb.View;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;

import no.uib.inf101.ImpossibleClimb.Inf101Graphics;
import no.uib.inf101.ImpossibleClimb.Game.GamePanel;
import no.uib.inf101.ImpossibleClimb.Game.GameState;
import no.uib.inf101.ImpossibleClimb.Interfaces.View.UIInterface;
import no.uib.inf101.ImpossibleClimb.Items.BigCheeseItem;
import no.uib.inf101.ImpossibleClimb.Items.CheeseItem;

public class UI implements UIInterface{
  
  private GamePanel gamePanel;
  private Graphics2D g2;
  private Font textFont;
  private Font victoryFont;
  private BufferedImage cheeseImage;
  private BufferedImage mainUI;
  private BufferedImage bigCheeseImage;
  private double timer;
  private DecimalFormat decimalFormat = new DecimalFormat("#0.00"); //Display two decimals

  private static final int ITEMWIDTH = 32;
  private static final int ITEMHEIGHT = 28;
  private static final int VICTORYITEMPOSY = 500;
  
  public UI(GamePanel gamePanel) {
    
    this.gamePanel = gamePanel;
    
    textFont = new Font("NewYorkItalic", Font.PLAIN, 25);
    victoryFont = new Font("NewYorkItalic", Font.BOLD, 90);
    
    CheeseItem cheeseItem = new CheeseItem();
    BigCheeseItem bigCheeseItem = new BigCheeseItem();
    
    cheeseImage = cheeseItem.image;
    bigCheeseImage = bigCheeseItem.image;
    mainUI = Inf101Graphics.loadImageFromResources("/UI/mainUI.png");
    
  }
  @Override
  public void drawUI(Graphics2D g2) {
    
    this.g2 = g2;
    
    if(gamePanel.gameState == GameState.VICTORY) {
      drawVictory();
    }
    
    if(gamePanel.gameState == GameState.ACTIVE_GAME) {
      drawPlay();
    }
    
    if(gamePanel.gameState == GameState.PAUSED) { 
      drawPause();
    }

    if(gamePanel.gameState == GameState.GAME_OVER) {
      drawGameOver();
    }
  }
  
  private void drawPause() {
    
    g2.setFont(victoryFont);
    
    Inf101Graphics.drawCenteredString(g2,"Paused ", GamePanel.SCREENWIDTH/2,GamePanel.SCREENHEIGHT/2);
  }
  
  private void drawPlay() {

    timer += (double)1/60; //timer for 60 FPS

    g2.setFont(textFont);
    g2.setColor(Color.ORANGE);
    
    g2.drawImage(mainUI, 0,0, GamePanel.SCREENWIDTH, GamePanel.TILESIZE, null);
    g2.drawImage(cheeseImage, 10,7,ITEMWIDTH, ITEMHEIGHT, null);
    g2.drawImage(bigCheeseImage, 82,9, ITEMWIDTH, ITEMHEIGHT, null);
    
    
    Inf101Graphics.drawCenteredString(g2,""+decimalFormat.format(timer), 725,25);
    Inf101Graphics.drawCenteredString(g2," "+gamePanel.player.cheeseScore, 55,25);
    Inf101Graphics.drawCenteredString(g2," "+gamePanel.player.bigCheeseScore + "/4", 130,25);
  }
  
  private void drawVictory() {
    
    g2.setFont(victoryFont);
    g2.setColor(Color.ORANGE);
    
    Inf101Graphics.drawCenteredString(g2,"Cheese Royale! ", GamePanel.SCREENWIDTH/2,GamePanel.SCREENHEIGHT/2);
    
    g2.setColor(Color.BLACK);
    g2.setFont(textFont);

    Inf101Graphics.drawCenteredString(g2,"Time: " + decimalFormat.format(timer), GamePanel.SCREENWIDTH/2,GamePanel.SCREENHEIGHT/(double)1.6);
    Inf101Graphics.drawCenteredString(g2,"Score:   " + "  " + gamePanel.player.cheeseScore + 
    "     " + gamePanel.player.bigCheeseScore, GamePanel.SCREENWIDTH/2,GamePanel.SCREENHEIGHT/(double)1.5);

    g2.drawImage(cheeseImage, GamePanel.SCREENWIDTH/2 - GamePanel.ORIGINALTILESIZE, VICTORYITEMPOSY, ITEMWIDTH, ITEMHEIGHT, null);
    g2.drawImage(bigCheeseImage, GamePanel.SCREENWIDTH/2 + GamePanel.TILESIZE, VICTORYITEMPOSY, ITEMWIDTH, ITEMHEIGHT, null);
  }
 
  private void drawGameOver() {

    g2.setFont(victoryFont);
    g2.setColor(Color.RED);
    
    Inf101Graphics.drawCenteredString(g2,"You Lost! ", GamePanel.SCREENWIDTH/2,GamePanel.SCREENHEIGHT/2);
    
    g2.setFont(textFont);
    g2.setColor(Color.RED);
    Inf101Graphics.drawCenteredString(g2,"NOOB", GamePanel.SCREENWIDTH/2,GamePanel.SCREENHEIGHT/(double)1.5);
  }
}
