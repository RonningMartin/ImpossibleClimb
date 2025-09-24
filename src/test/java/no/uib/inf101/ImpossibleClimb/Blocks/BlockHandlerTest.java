package no.uib.inf101.ImpossibleClimb.Blocks;

import org.junit.jupiter.api.Test;

import no.uib.inf101.ImpossibleClimb.Controller.Controller;
import no.uib.inf101.ImpossibleClimb.Entity.Entity;
import no.uib.inf101.ImpossibleClimb.Entity.Player;
import no.uib.inf101.ImpossibleClimb.Game.CollisionHandler;
import no.uib.inf101.ImpossibleClimb.Game.GamePanel;
import static org.junit.jupiter.api.Assertions.*;

public class BlockHandlerTest {

  @Test
  public void testCheckTile_NoCollision_Vertical() {
    GamePanel gamePanel = new GamePanel();
    CollisionHandler handler = new CollisionHandler(gamePanel); // Mock GamePanel
    Entity entity = new Entity();
    Controller controller = new Controller(gamePanel);
    Player player = new Player(gamePanel, controller);
    entity.worldX = 100;
    entity.worldY = 100;
    player.hitBoxForMovement.width = 32;
    player.hitBoxForMovement.height = 32;
    entity.speed = 5;
  
    // Set entity to be falling 
    entity.falling = "yes"; 
    handler.checkTile(player);
  
    // Entity Y position should have changed due to no collision
    assertTrue(player.worldY != 100);
  
    // Reset entity position for next test
    player.worldY = 100;
  
    // Set entity to be left 
    player.falling = "no"; 
    player.direction = "front";
    handler.checkTile(player);
  
    // Entity Y position should not have changed 
    assertTrue(player.worldY == 100);
  }
}