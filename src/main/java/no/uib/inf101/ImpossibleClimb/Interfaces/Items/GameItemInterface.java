package no.uib.inf101.ImpossibleClimb.Interfaces.Items;

import java.awt.Graphics2D;

import no.uib.inf101.ImpossibleClimb.Game.GamePanel;

public interface GameItemInterface {
  
  /**
  * Draws the item on the screen using the specified graphics context.
  * The method calculates the position of the item on the screen based on its world coordinates,
  * and the game panel's screen size.
  *
  * @param g2 The graphics context (Graphics2D) to use for drawing the item.
  * @param gamePanel The game panel that provides the necessary context such as the player's position
  *                  and the screen size for rendering.
  */
  void drawItem(Graphics2D g2, GamePanel gamePanel);
} 

