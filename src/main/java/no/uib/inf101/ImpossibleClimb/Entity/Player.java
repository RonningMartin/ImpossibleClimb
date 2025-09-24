package no.uib.inf101.ImpossibleClimb.Entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import no.uib.inf101.ImpossibleClimb.Inf101Graphics;
import no.uib.inf101.ImpossibleClimb.Controller.Controller;
import no.uib.inf101.ImpossibleClimb.Game.GamePanel;
import no.uib.inf101.ImpossibleClimb.Game.GameState;
import no.uib.inf101.ImpossibleClimb.Interfaces.Entity.PlayerInterface;

/**
 * The `Player` class represents a player in the game.
 * It extends the `Entity` class and implements the `PlayerInterface`.
 * It handles player-specific functionalities such as movement, collision, and drawing the player.
 */
public class Player extends Entity implements PlayerInterface {
  
  private GamePanel gamePanel;
  private Controller controller;
  private int FPSCounter = 0;
  private int jumoLength = 20;
  private int gravity = 2; // speed player is falling
  private int gravityCounter = 0;
  public int cheeseScore = 0;
  public int bigCheeseScore = 0;
  
  private static final int STARTY = 2600;
  private static final int MOVEMENTSPEED = 5;
  private static final int JUMPSPEED = 10;
  private static final int MARGIN = 30;
  public final int screenViewX;
  public final int screenViewY;
  
  public Player (GamePanel gamePanel, Controller controller) {
    
    this.gamePanel = gamePanel;
    this.controller = controller;
    
    //X AND Y value for player visible in screen.
    screenViewX = GamePanel.SCREENWIDTH/2 - (GamePanel.TILESIZE/2); 
    screenViewY = GamePanel.SCREENHEIGHT - (GamePanel.TILESIZE*3);  
    
    //HitBox for player
    hitBoxForMovement = new Rectangle(10, 0, GamePanel.TILESIZE - MARGIN, GamePanel.TILESIZE - MARGIN);
    hitBoxForGravity = new Rectangle(10, 0, GamePanel.TILESIZE - MARGIN, GamePanel.TILESIZE);
    
    //Defualt hitbox
    solidAreaDefualtX = hitBoxForMovement.x; 
    solidAreaDefualtY = hitBoxForMovement.y;
    
    
    deafultValues();
    getPlayerImage();
    
  }
  private void deafultValues() {
    
    worldX = 0; //x position of player
    worldY = STARTY; //y position of player
    speed = MOVEMENTSPEED; // movement speed of player
    jumpSpeed = JUMPSPEED; 
    direction = "front";
    falling = "yes";
  }
  
  private void getPlayerImage(){
    
    left = Inf101Graphics.loadImageFromResources("/player/GuyLeft.png");
    left2 = Inf101Graphics.loadImageFromResources("/player/GuyLeft2.png");
    right = Inf101Graphics.loadImageFromResources("/player/GuyRight.png");
    right2 = Inf101Graphics.loadImageFromResources("/player/GuyRight2.png");
    front = Inf101Graphics.loadImageFromResources("/player/GuyFront.png");
    jump = Inf101Graphics.loadImageFromResources("/player/GuyJump.png");
    slidingLeft = Inf101Graphics.loadImageFromResources("/player/GuySlidingLeft.png");
    slidingRight = Inf101Graphics.loadImageFromResources("/player/GuySlidingRight.png");
    
  }
  
  @Override
  public void update() {
    
    updateGravity();  
    InBoundsX();   
    playerMovement();   
    playerCollision();
    spriteAnimation();
    
  }
  
  private void collectItem(int i) {
    
    //If index "i" is 999, then player is not colliding with an item.
    if(i != 999) {
      
      String itemName = gamePanel.gameItem[i].name;
      
      switch (itemName) {
        case "cheese":
        gamePanel.playSoundEffect(2);
        cheeseScore++;
        removeItem(i);
        break;
        
        case "bigCheese":
        gamePanel.playSoundEffect(4);
        gamePanel.playSoundEffect(5);
        bigCheeseScore++;
        removeItem(i);
        break;
        
        case "victoryThropy":
        gamePanel.playSoundEffect(3);
        gamePanel.playSoundEffect(8);
        gamePanel.gameState = GameState.VICTORY;
        break;
        
        case "spike":
        gamePanel.playSoundEffect(6);
        gamePanel.playSoundEffect(7);
        gamePanel.gameState = GameState.GAME_OVER;
        break;
        
        default:
        break;
      }
    }
  }

  @Override
  public void draw(Graphics2D g2) {
    
    BufferedImage image = null;
    
    switch (direction) {
      case "front": image = front; break;
      
      case "left": 
      
      if (spriteNum == 1) {
        image = left;
      }
      if (spriteNum == 2) {
        image = left2;
      }
      break;
      
      case "right":
      if (spriteNum == 1) {
        image = right;
      }
      if (spriteNum == 2) {
        image = right2;
      }
      break;
      
      case "jump": image = jump; break;
      
      case "slidingRight": image = slidingRight; break;
      
      case "slidingLeft": image = slidingLeft; break;
      
      default:
      break;
    }
    
    g2.drawImage(image, worldX, screenViewY, GamePanel.TILESIZE, GamePanel.TILESIZE, null);
    
  }
  
  private void updateGravity() {
    
    garvityOn = false;
    
    gamePanel.collisionHandler.checkTileGravity(this);
    
    //If player is falling, move player down accelerating +1 each even number utntill 10, and/or collision.
    if(garvityOn == false)
    
    switch (falling) {
      case "yes":
      worldY = worldY + gravity;
      gravityCounter++;
      
      if (gravityCounter % 2 == 0 && gravity <= 10) {
        gravity++;
      }
      break;
      default:
      break;
    }
    
    gamePanel.collisionHandler.checkTileGravity(this);
    
    //If collision, player can jump again.
    if(garvityOn == true && falling == "no" && controller.jumping == true) {
      falling = "yes";
      direction = "front";
      controller.jumping = false;
      FPSCounter = 0;
    }
  }
  
  private void InBoundsX() {
    if (worldX > INBOUNDSRIGHTX) {
      worldX = INBOUNDSLEFTY;
    }
    if (worldX < INBOUNDSLEFTY) {
      worldX = INBOUNDSRIGHTX;
    }
  }
  
  private void playerMovement() {
    if(controller.jumping == true && canJump == true) {
      
      if (FPSCounter == 0) {
        gamePanel.playSoundEffect(1);
      }
      resetGravity(); 
      falling = "no";
      direction = "jump";
      FPSCounter++;
      
      if(FPSCounter <= jumoLength) {
        worldY = worldY - jumpSpeed;
        if (FPSCounter == jumoLength) {
          controller.jumping = false;
          resetFPScount();
          falling = "yes";
          direction = "front";
          canJump = false; 
        }
      }
    }
    
    if(controller.leftPressed == true) {
      direction = "left";
      
    }
    else if(controller.rightPressed == true ) {
      direction = "right";
      
    }
    else if(controller.frontFace == true) {
      direction = "front";
    }
  }
  
  private void playerCollision() {

    collisionOn = false; //Set collisionOn to false as defualt
    gamePanel.collisionHandler.checkTile(this);
    
    //collision if hitting the side of a block
    if (collisionOn == true){
      controller.jumping = false;
      falling = "yes";
      resetFPScount();
      resetGravity();
    }
    
    //Check object collision
    int itemIndex = gamePanel.collisionHandler.checkItem(this, true);
    collectItem(itemIndex);
    
    //Chech left and right collision, if false then player can move
    if(collisionOn == false)
    
    switch (direction) {
      case "left": worldX -= speed; break;
      
      case "right": worldX += speed; break;
      
      default: break;
    }
    
  }
  
  private void spriteAnimation() {
    //Updates spriteCounter + 1 every frame, after 10 frames change the sprite.
    spriteCounter++;
    if(spriteCounter > 10) {
      if (spriteNum == 1) {
        spriteNum = 2;
      }
      else if (spriteNum == 2) {
        spriteNum = 1;
      }
      spriteCounter = 0;
    }
  }

  private void resetGravity() {
    gravity = 1;
  }
  
  private void removeItem(int i) {
    gamePanel.gameItem[i] = null;
  }
  
  private void resetFPScount() {
    FPSCounter = 0;
  }
}

