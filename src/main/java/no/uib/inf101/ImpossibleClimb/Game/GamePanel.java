package no.uib.inf101.ImpossibleClimb.Game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

import no.uib.inf101.ImpossibleClimb.Controller.Controller;
import no.uib.inf101.ImpossibleClimb.Entity.Player;
import no.uib.inf101.ImpossibleClimb.Interfaces.Game.GamePanelInterface;
import no.uib.inf101.ImpossibleClimb.Items.gameItem;
import no.uib.inf101.ImpossibleClimb.View.Background;
import no.uib.inf101.ImpossibleClimb.View.BlockHandler;
import no.uib.inf101.ImpossibleClimb.View.TitleScreen;
import no.uib.inf101.ImpossibleClimb.View.UI;


public class GamePanel extends JPanel implements GamePanelInterface, Runnable{
  
  //Screen settings for JFrame
  
  public static final int ORIGINALTILESIZE = 16; //16x16 pixel size for each tile.
  public static final int SCALE = 3; //How many times we scale up the tileSize 
  public static final int TILESIZE = ORIGINALTILESIZE* SCALE; //Scale up to 48x48 so sprites are more vissible on a modern screen
  public static final int SCREENCOL = 16;
  public static final int SCREENROW = 16;
  public static final int SCREENWIDTH = TILESIZE * SCREENCOL; //768
  public static final int SCREENHEIGHT = TILESIZE * SCREENROW; //768
  
  //Stage settings
  public static final int STAGECOL = 64;
  public static final int STAGEROW = 64;
  public static final int STAGEWIDTH = TILESIZE * STAGECOL;
  public static final int STAGEHEIGHT = TILESIZE * STAGEROW;
  
  private static final int FPS = 60;
  
  public Background background = new Background(this);
  public BlockHandler blockHandler = new BlockHandler(this);
  public Controller controller = new Controller(this);
  public Sound backgroundMusic = new Sound();
  public Sound soundEffect = new Sound();
  public CollisionHandler collisionHandler = new CollisionHandler(this);
  public ItemPlacer itemPlacer = new ItemPlacer(this);
  public TitleScreen titleScreen = new TitleScreen(this);
  public UI ui = new UI(this);
  
  public Thread gameThread;
  
  public Player player = new Player(this, controller);
  public gameItem gameItem[] = new gameItem[34];
  
  //Game state
  public GameState gameState;
  
  public GamePanel() {
    
    initializePanel();
  }
  
  private void initializePanel() {
    this.setPreferredSize(new Dimension(SCREENWIDTH, SCREENHEIGHT));
    this.setBackground(Color.BLACK);
    this.setDoubleBuffered(true);
    this.addKeyListener(controller);
    this.setFocusable(true);
  }

  @Override
  public void stageSetup() {
    
    playSoundEffect(9);
    startBackgroundMusic(0);
    this.gameState = GameState.WELCOME_SCREEN;
    itemPlacer.placeItem();
    
  }
  
  @Override
  public void gameThreadStart() {
    
    gameThread = new Thread(this);
    gameThread.start();
  }
  
  /*
  * 1: Updates information realted to the game loop.
  * 
  * 2: Draws the screen with the related information.
  */
  @Override
  public void run() {
    
    gameLoop();
  }
  
  //https://www.youtube.com/watch?v=VpH33Uw-_0E&list=PL_QPQmz5C6WUF-pOQDsbsKbaBZqXj4qSq&index=2
  private void gameLoop() {
    long timer = 0;
    long FPSCount = 0;
    double intervalPerDraw = 1000000000.0 / FPS; // 0.016666 seconds per draw
    double delta = 0;
    long lastTime = System.nanoTime();
    long currentTime;
    
    while (gameThread != null) {
      currentTime = System.nanoTime();
      delta += (currentTime - lastTime) / intervalPerDraw;
      timer += (currentTime - lastTime);
      lastTime = currentTime;
      
      if (delta >= 1) {
        update();
        repaint();
        delta--;
        FPSCount++;
      }
      
      if (timer >= 1000000000) {
        System.out.println("FPS: " + FPSCount); // Display FPS count
        FPSCount = 0;
        timer = 0;
      }
    }
  }
  public void update() {
    
    if(gameState == GameState.ACTIVE_GAME) {
      player.update();
    }
    
    if(gameState == GameState.GAME_OVER || gameState == GameState.VICTORY) {
      stopBackgroundMusic();
    }
  }
  
  @Override
  public void paintComponent(Graphics g) {
    
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D)g;
    drawComponents(g2);
    
    
  }
  
  private void drawComponents(Graphics2D g2) {
    background.drawBackground(g2);
    blockHandler.drawBlock(g2);
    drawItems(g2);
    player.draw(g2);
    titleScreen.drawTitleScreen(g2);
    ui.drawUI(g2);
    g2.dispose();
  }
  
  private void drawItems(Graphics2D g2) {
    for (int index = 0; index < gameItem.length; index++) {
      if (gameItem[index] != null) {
        gameItem[index].drawItem(g2, this);
      }
    }
  }
  @Override
  public void startBackgroundMusic(int i) {
    
    backgroundMusic.setFiles(i);
    backgroundMusic.play();
    backgroundMusic.loop();
  }
  
  @Override
  public void stopBackgroundMusic() {
    
    backgroundMusic.stop();
    
  }
  
  @Override
  public void playSoundEffect(int i) {
    
    soundEffect.setFiles(i);
    soundEffect.play();
  }
  
  
}
