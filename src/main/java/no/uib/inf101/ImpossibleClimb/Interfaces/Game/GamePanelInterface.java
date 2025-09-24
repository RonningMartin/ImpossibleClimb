package no.uib.inf101.ImpossibleClimb.Interfaces.Game;

import java.awt.Graphics;

  /**
  * The `GamePanelInterface` defines the methods necessary for managing game panel operations such as setup,
  * game thread management, game updates, rendering, and audio management in a game.
  */
  public interface GamePanelInterface {
  
    /**
    * Initializes the game stage.
    *
    * This method is responsible for setting up the game stage, including initializing game entities,
    * loading resources, and performing any other necessary preparations before the game starts.
    */
   void stageSetup();
    
    /**
    * Starts the game thread.
    *
    * This method should initiate the game's main execution thread, allowing the game to start running.
    * The thread will handle game updates and rendering as needed.
    */
    void gameThreadStart();
    
    /**
    * Updates the game state.
    *
    * This method is called regularly to update the state of the game, including updating entities,
    * handling user input, and other game-related logic. It should be called in the game's main loop.
    */
    void update();
    
    /**
    * Renders the game components.
    *
    * This method should handle drawing the game elements onto the provided `Graphics` object.
    * It is responsible for rendering the game environment, entities, and other visuals.
    *
    * @param g The `Graphics` object used for rendering the game components.
    */
    void paintComponent(Graphics g);
    
    /**
    * Starts playing background music.
    *
    * This method should start playing background music in the game. The parameter specifies the track to play.
    *
    * @param i The index of the background music track to play.
    */
    void startBackgroundMusic(int i);
    
    /**
    * Stops playing background music.
    *
    * This method should stop the currently playing background music in the game.
    */
    void stopBackgroundMusic();
    
    /**
    * Plays a sound effect.
    *
    * This method should play a specified sound effect in the game.
    *
    * @param i The index of the sound effect to play.
    */
    void playSoundEffect(int i);
  }

