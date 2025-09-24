package no.uib.inf101.ImpossibleClimb.EntityTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import no.uib.inf101.ImpossibleClimb.Controller.Controller;
import no.uib.inf101.ImpossibleClimb.Entity.Player;
import no.uib.inf101.ImpossibleClimb.Game.GamePanel;


import org.junit.jupiter.api.Assertions;


public class PlayerTest {
  
  
  GamePanel gamePanel = new GamePanel();
  Controller controller = new Controller(gamePanel);
  Player player = new Player(gamePanel, controller);
  
  
  
  
  
  @Test
  public void testPlayerLeftDirection() {
    GamePanel gamePanel = new GamePanel();
    Player player = gamePanel.player;
    
    // Simulate pressing the space bar to jump
    gamePanel.controller.leftPressed = true;
    player.update();
    assertEquals(player.direction, "left");   
  }
  
  @Test
  public void testPlayerRightDirection() {
    GamePanel gamePanel = new GamePanel();
    Player player = gamePanel.player;
    
    // Simulate pressing the space bar to jump
    gamePanel.controller.rightPressed = true;
    player.update();
    assertEquals(player.direction, "right");   
  }
  
  @Test
  public void testPlayerJump() {
    // Set up the game panel and player
    gamePanel.gameThreadStart();
    
    Player player = gamePanel.player;
    Controller controller = gamePanel.controller;
    
    // Record the initial y-coordinate of the player
    int initialY = player.worldY;
    
    // Simulate pressing the space key to make the player jump
    controller.jumping = true;
    
    // Update the player to simulate one frame of the game loop
    player.update();
    
    
    // Verify that the player's y-coordinate has decreased (player jumped)
    Assertions.assertTrue(player.screenViewY < initialY, "Player should jump and decrease its y-coordinate");
  }
  
  @Test
  public void testDeafultValues() {
    // Test the default values set in the Player constructor
    assertEquals(0, player.worldX);
    assertEquals(2600, player.worldY); // STARTY value
    assertEquals(5, player.speed); // MOVEMENTSPEED
    assertEquals(10, player.jumpSpeed); // JUMPSPEED
    assertEquals("front", player.direction);
    assertEquals("yes", player.falling);
  }
  
  @Test
  public void testPlayerMovement2() {
    
    // Test player movement to the left
    GamePanel gamePanel = new GamePanel();
    Controller controller = new Controller(gamePanel);
    Player player = new Player(gamePanel, controller);
    controller.leftPressed = true;
    player.update();
    assertEquals("left", player.direction);
    assertEquals(-5, player.worldX); // Assuming initial worldX = 0
    
    // Test if player moves mack to initial worldX = 0
    controller.leftPressed = false;
    controller.rightPressed = true;
    player.update();
    assertEquals("right", player.direction);
    assertEquals(0, player.worldX);
  } 
  
  
  
  @Test
  
  public void testUpdate() {
    // Set the initial state of the player
    player.worldX = 0;
    player.worldY = 2600;
    player.direction = "front";
    
    // Simulate controller inputs
    controller.leftPressed = true;
    
    // Call the update method
    player.update();
    
    
    // Verify that the player moved left
    assertEquals(-player.speed, player.worldX);
    
    // Verify that the player jumped
    assertEquals("left", player.direction);
  }
}






