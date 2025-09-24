package no.uib.inf101.ImpossibleClimb.Entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {
  
  public int worldX, worldY; //X and Y for the whole stage map used to handle player
  public int stageX, stageY; //X and Y for the whole stage map used to generate blocks

  public int speed;
  public int jumpSpeed;
  public int gravity;
  public String direction;
  public String falling;
  public Rectangle hitBoxForMovement; 
  public Rectangle hitBoxForGravity;
  public Rectangle hitBox;
  public int solidAreaDefualtX, solidAreaDefualtY;
  public boolean collisionOn = false; //Collison is on when entity collides with a block.
  public boolean garvityOn = false; //Gravity is on unless entity is in a jump.
  public boolean canJump = false; 
  
  //sprites for an entity.
  protected BufferedImage up, down, left, right, left2, right2, front, jump, fall, slidingLeft, slidingRight;

  protected int spriteCounter = 0;
  protected int spriteNum = 1; 
  protected int FPSCounter;
  protected int FPSNum = 1;
  protected static final int INBOUNDSRIGHTX = 765;
  protected static final int INBOUNDSLEFTY = -30;
}