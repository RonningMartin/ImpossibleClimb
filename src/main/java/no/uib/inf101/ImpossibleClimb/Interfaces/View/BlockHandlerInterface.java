package no.uib.inf101.ImpossibleClimb.Interfaces.View;

import java.awt.Graphics2D;

public interface  BlockHandlerInterface {
  
  
  /**
  * Draws the blocks on the game screen to generate a stage difened by a .txt file.
  *
  * @param g2 The Graphics2D object used for drawing the blocks.
  *
  * This method iterates through the stage blocks in the game and draws each block that is
  * visible on the current screen. It calculates the positions of each block based on the current
  * game panel settings, such as the player's position and screen view.
  *
  * The method only renders blocks that are within the visible range on the X axis to optimize
  * rendering performance. It calculates the position of each block based on its coordinates
  * and uses the `Graphics2D` object to draw the block's image at the calculated position.
  */
  void drawBlock(Graphics2D g2);
  
  
} 