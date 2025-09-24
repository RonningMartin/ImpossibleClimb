package no.uib.inf101.ImpossibleClimb.Interfaces.View;

import java.awt.Graphics2D;

public interface UIInterface {
  
  /**
  * Draws the user interface UI based on the current game state.
  *
  * @param g2 The Graphics2D object used for drawing the UI elements.
  *
  * This method checks the current game state of the game panel and invokes different
  * methods to draw the appropriate UI elements based on the game state:
  *
  * - If the game state is `VICTORY`, the `drawVictory` method is called to draw the victory screen.
  * - If the game state is `ACTIVE_GAME`, the `drawPlay` method is called to draw the active game UI.
  * - If the game state is `PAUSED`, the `drawPause` method is called to draw the paused game UI.
  * - If the game state is `GAME_OVER`, the `drawGameOver` method is called to draw the game over screen.
  *
  * The method ensures that the user interface is rendered according to the current state of the game,
  * providing visual feedback to the player.
  */
  void drawUI(Graphics2D g2);
}
