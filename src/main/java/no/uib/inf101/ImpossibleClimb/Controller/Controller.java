package no.uib.inf101.ImpossibleClimb.Controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import no.uib.inf101.ImpossibleClimb.Game.GamePanel;
import no.uib.inf101.ImpossibleClimb.Game.GameState;

public class Controller implements KeyListener{
  
  private GamePanel gamePanel;
  
  public boolean leftPressed, rightPressed, jumping, frontFace;
  public boolean inJump = false;
  
  public Controller(GamePanel gamePanel) {
    this.gamePanel = gamePanel;
  }
  
  @Override
  public void keyTyped(KeyEvent e) {
    
  }
  
  @Override
  public void keyPressed(KeyEvent e) {
    
    int key = e.getKeyCode();
    if (key == KeyEvent.VK_SPACE && !jumping){
      frontFace = false;
      jumping = true;
    }
    if (key == KeyEvent.VK_LEFT) {
      frontFace = false;
      leftPressed = true;
    }
    if (key == KeyEvent.VK_RIGHT) {
      frontFace = false;
      rightPressed = true;
    } 
    if (key == KeyEvent.VK_P) {
      if(gamePanel.gameState == GameState.ACTIVE_GAME) {
        gamePanel.gameState = GameState.PAUSED ;
      }
      else if(gamePanel.gameState == GameState.PAUSED) {
        gamePanel.gameState = GameState.ACTIVE_GAME;
      }
    }
    if (key == KeyEvent.VK_E) {
      if(gamePanel.gameState == GameState.WELCOME_SCREEN) {
        gamePanel.playSoundEffect(9);
        gamePanel.gameState = GameState.ACTIVE_GAME ;
      }
    }
  }
  
  @Override
  public void keyReleased(KeyEvent e) {
    int key = e.getKeyCode();
    if (key == KeyEvent.VK_LEFT) {
      leftPressed = false;
      frontFace = true;
    }
    if (key == KeyEvent.VK_RIGHT) {
      rightPressed = false;
      frontFace = true;
    }
  }
  
}
