package no.uib.inf101.ImpossibleClimb.Interfaces.Entity;

import java.awt.Graphics2D;

/**
* The `PlayerInterface` interface defines the methods that must be implemented by a player entity in the game.
* It specifies the required methods for updating and drawing the player.
*/
public interface PlayerInterface {
  /**
  * Draws the player on the screen using the specified graphics context.
  *
  * @param g2 the graphics context to draw on
  */
  void draw(Graphics2D g2);
  /**
  * Updates the state of the player, including any necessary actions such as movement and collision detection.
  */
  void update();
}
