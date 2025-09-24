package no.uib.inf101.ImpossibleClimb.Interfaces.View;

import java.awt.Graphics2D;

public interface BackGroundInterface {
  
  /**
  * Draws the background on the screen, behind the generated blocks. Visible when blocks have transparent parts.
  *
  * @param g2 The Graphics2D object used for drawing the background.
  * 
  * This method calculates the number of columns and rows needed to fill the screen based on
  * the screen width and height and the tile size. It then iterates through each row and column
  * to draw the background image at the calculated coordinates, effectively filling the entire
  * screen with the background image.
  */
  void drawBackground(Graphics2D g2);
  
}
