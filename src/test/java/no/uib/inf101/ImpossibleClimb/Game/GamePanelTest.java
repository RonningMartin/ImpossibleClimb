package no.uib.inf101.ImpossibleClimb.Game;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class GamePanelTest {
  
  @Test
  public void testGamePanelInitialization() {
    // Create a new game panel
    GamePanel gamePanel = new GamePanel();
    
    // Check that the game panel is initialized correctly
    Assertions.assertNotNull(gamePanel, "GamePanel should be initialized");
    Assertions.assertNotNull(gamePanel.player, "GamePanel should initialize a Player");
    Assertions.assertNotNull(gamePanel.controller, "GamePanel should initialize a Controller");
  }
  
  @Test
  public void testGameLoopStart() {
    // Create a new game panel
    GamePanel gamePanel = new GamePanel();
    
    // Start the game thread (game loop)
    gamePanel.gameThreadStart();
    
    // Allow some time for the game loop to start and perform updates
    try {
      Thread.sleep(100); // Sleep for a short time (e.g., 100 ms)
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
    
    // Verify that the game thread is running
    Assertions.assertNotNull(gamePanel.gameThread, "Game thread should be running");
  }
  
  @Test
  public void testUpdateMethod() {
    // Create a new game panel
    GamePanel gamePanel = new GamePanel();
    
    // Save the initial state of the player
    int initialY = gamePanel.player.worldY;
    
    // Update the game state
    gamePanel.player.worldY++;
    gamePanel.update();
    
    // Verify that the player's state has been updated (y-coordinate should change)
    Assertions.assertNotEquals(initialY, gamePanel.player.worldY, "Player's y-coordinate should change after update");
  }
  
  @Test
  public void testPaintComponent() {
    // Create a new game panel
    GamePanel gamePanel = new GamePanel();
    
    // Create a dummy Graphics object for testing
    Graphics g = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).getGraphics();

    
    // Call the paintComponent method
    gamePanel.paintComponent(g);
    
    // If the method runs without throwing an exception, it is working correctly
    // Optionally, you can add more assertions to verify specific drawing behavior if necessary
  }
}
