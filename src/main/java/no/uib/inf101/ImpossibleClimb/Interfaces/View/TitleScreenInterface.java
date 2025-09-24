package no.uib.inf101.ImpossibleClimb.Interfaces.View;

import java.awt.Graphics2D;

public interface TitleScreenInterface {
  
  /**
  * Draws the title screen of the game.
  *
  * @param g2 The Graphics2D object used for drawing the title screen.
  *
  * This method checks if the current game state is `WELCOME_SCREEN`. If the game state
  * matches, it draws the title screen background image on the entire screen using the
  * provided `Graphics2D` object. The image is scaled to fit the screen width and height.
  */
  void drawTitleScreen(Graphics2D g2);
}


