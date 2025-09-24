package no.uib.inf101.ImpossibleClimb.Game;

import no.uib.inf101.ImpossibleClimb.Entity.Entity;
import no.uib.inf101.ImpossibleClimb.Interfaces.Game.CollisionHandlerInterface;

public class CollisionHandler implements CollisionHandlerInterface{
  
  private GamePanel gamePanel;
  private static final int YMARGIN = 48 * 5; //player´s pos is 48*5 lower then center of screen
  private static final int RIGHTXMARGIN = 10;
  
  public CollisionHandler(GamePanel gamePanel) {
    
    this.gamePanel = gamePanel;
    
  }
  @Override
  public void checkTile(Entity entity) {
    
    int entityStageLeftX = entity.worldX + entity.hitBoxForMovement.x;
    int entityStageRightX = entity.worldX + RIGHTXMARGIN + entity.hitBoxForMovement.x + entity.hitBoxForMovement.width;
    int entityTopY = (entity.worldY + YMARGIN) + entity.hitBoxForMovement.y;
    int entityBottemY = (entity.worldY + YMARGIN) + entity.hitBoxForMovement.y + entity.hitBoxForMovement.height;
    
    int entityLeftCol = entityStageLeftX / GamePanel.TILESIZE;
    int entityRightCol = entityStageRightX / GamePanel.TILESIZE;
    int entityTopRow = entityTopY / GamePanel.TILESIZE;
    int entityBottemRow = entityBottemY / GamePanel.TILESIZE;
    
    int blockNum1 = 0; 
    int blockNum2 = 0;
    
    switch (entity.direction) {
      
      case "jump":
      //check where players position will be after player moves
      handleJump(entity, entityTopY, entityLeftCol, entityTopRow, entityRightCol, blockNum1, blockNum2);
      break;
      case "left":
      
      //check where players position will be after player moves
      handleLeft(entity, entityStageLeftX, entityLeftCol, entityTopRow, entityBottemRow, blockNum1, blockNum2); 
      break;
      case "right":
      
      //check where players position will be after player moves
      handleRight(entity, entityStageRightX, entityRightCol, entityTopRow, entityBottemRow, blockNum1, blockNum2);
      
      break;
      case "falling":
      //check where players position will be after player moves
      handleFalling(entity, entityTopRow, entityRightCol, entityLeftCol, entityBottemRow, blockNum1, blockNum2);
      break;
      default:
      break;
    } 
  }
  
  private boolean handleCollision(int i, int j) {
    if(gamePanel.blockHandler.block[i].collision == true || 
    gamePanel.blockHandler.block[j].collision == true) {
      return true;
    }
    else {
      return false;}
    }
    
    private void handleJump(Entity entity, int eTopY, int eLeftCol, int eTopRow, int eRightCol, int bk1, int bk2) {
      eTopRow = (eTopY - entity.speed)/GamePanel.TILESIZE;
      bk1 = gamePanel.blockHandler.stageBlocks[eLeftCol][eTopRow];
      bk2 = gamePanel.blockHandler.stageBlocks[eRightCol][eTopRow];
      
      if(handleCollision(bk1, bk2)) {
        
        entity.collisionOn = true;
      }
    }
    
    private void handleLeft(Entity entity, int eStageLeftX, int eLeftCol, int eTopRow, int eBottemRow, int bk1, int bk2) {
      eLeftCol = (eStageLeftX - entity.speed)/GamePanel.TILESIZE;
      bk1 = gamePanel.blockHandler.stageBlocks[eLeftCol][eTopRow];
      bk2 = gamePanel.blockHandler.stageBlocks[eLeftCol][eBottemRow];
      
      if(handleCollision(bk1, bk2)) {
        
        entity.collisionOn = true;
        entity.direction = "slidingRight"; 
      }
    }
    
    private void handleRight(Entity entity, int eStageRightX, int eRightCol, int eTopRow, int eBottemRow, int bk1, int bk2) {
      eRightCol = (eStageRightX - entity.speed)/GamePanel.TILESIZE;
      bk1 = gamePanel.blockHandler.stageBlocks[eRightCol][eTopRow];
      bk2 = gamePanel.blockHandler.stageBlocks[eRightCol][eBottemRow];
      
      if(handleCollision(bk1, bk2)) {
        
        entity.collisionOn = true;
        entity.direction = "slidingLeft"; 
      }
    }
    
    private void handleFalling(Entity entity, int eBottomY, int eRightCol, int eLeftCol, int eBottemRow, int bk1, int bk2) {
      eBottemRow = (eBottomY - entity.speed)/GamePanel.TILESIZE;
      bk1 = gamePanel.blockHandler.stageBlocks[eLeftCol][eBottemRow];
      bk1 = gamePanel.blockHandler.stageBlocks[eRightCol][eBottemRow];
      
      if(handleCollision(bk1, bk2)) {
        
        entity.collisionOn = true;
      }
    }
    
    
    @Override
    public void checkTileGravity(Entity entity) {
      
      int entityStageLeftX = entity.worldX + entity.hitBoxForGravity.x;
      int entityStageRightX = entity.worldX + entity.hitBoxForGravity.x + entity.hitBoxForGravity.width;
      int entityTopY = (entity.worldY + YMARGIN) + entity.hitBoxForGravity.y;
      int entityBottemY = (entity.worldY + YMARGIN) + entity.hitBoxForGravity.y + entity.hitBoxForGravity.height;
      
      int entityLeftCol = entityStageLeftX / GamePanel.TILESIZE;
      int entityRightCol = entityStageRightX / GamePanel.TILESIZE;
      int entityTopRow = entityTopY / GamePanel.TILESIZE;
      int entityBottemRow = entityBottemY / GamePanel.TILESIZE;
      
      int blockNum1, blockNum2;
      
      switch (entity.falling) {
        case "yes":
        //check where players position will be after player moves
        entityBottemRow = (entityBottemY - entity.speed)/GamePanel.TILESIZE;
        blockNum1 = gamePanel.blockHandler.stageBlocks[entityLeftCol][entityBottemRow];
        blockNum2 = gamePanel.blockHandler.stageBlocks[entityRightCol][entityBottemRow];
        
        if(gamePanel.blockHandler.block[blockNum1].collision == true || 
        gamePanel.blockHandler.block[blockNum2].collision == true) {
          
          entity.garvityOn = true;
          entity.canJump = true;
        } 
        break;
        
        case "no":
        //check where players position will be after player moves
        entityTopRow = (entityTopY - entity.speed)/GamePanel.TILESIZE;
        blockNum1 = gamePanel.blockHandler.stageBlocks[entityLeftCol][entityTopRow];
        blockNum2 = gamePanel.blockHandler.stageBlocks[entityRightCol][entityTopRow];
        
        if(gamePanel.blockHandler.block[blockNum1].collision == true || 
        gamePanel.blockHandler.block[blockNum2].collision == true) {
          
          entity.garvityOn = true;
        } 
        break;
        default:
        break;
      }
    }
    
    //Check if player is colliding with a object, if true, retuen the index of the object.
    @Override
    public int checkItem(Entity entity, boolean player) {
      
      int index = 999;
      
      for (int i = 0; i < gamePanel.gameItem.length; i++) {
        
        if (gamePanel.gameItem[i] != null) {
          
          //Get entitys hitbox position
          
          entity.hitBoxForMovement.x = entity.worldX + entity.hitBoxForMovement.x;
          entity.hitBoxForMovement.y = entity.worldY + entity.hitBoxForMovement.y;
          
          //Get the items hitbox position
          
          gamePanel.gameItem[i].solidArea.x = (gamePanel.gameItem[i].worldX + gamePanel.gameItem[i].solidArea.x);
          gamePanel.gameItem[i].solidArea.y = (gamePanel.gameItem[i].worldY + gamePanel.gameItem[i].solidArea.y) - YMARGIN;
          
          switch (entity.direction) {
            case "jump":
            entity.hitBoxForMovement.y -= entity.jumpSpeed;
            index = itemIsColliding(i, entity, player, index);
            break;
            case "left":
            entity.hitBoxForMovement.x -= entity.speed;
            index = itemIsColliding(i, entity, player, index);
            break;
            case "right":
            entity.hitBoxForMovement.x -= entity.speed;
            index = itemIsColliding(i, entity, player, index);
            break;
            case "front":
            entity.hitBoxForMovement.x -= entity.speed;
            index = itemIsColliding(i, entity, player, index);
            break;
            case "slidingLeft":
            index = itemIsColliding(i, entity, player, index);
            break;
            case "slidingRight":
            entity.hitBoxForMovement.x -= entity.speed;
            index = itemIsColliding(i, entity, player, index);
            break;
            default:
            break;
          }
          //set back to defualt values
          entity.hitBoxForMovement.x = entity.solidAreaDefualtX;
          entity.hitBoxForMovement.y = entity.solidAreaDefualtY;
          gamePanel.gameItem[i].solidArea.x = gamePanel.gameItem[i].solidAreaDefualtX;
          gamePanel.gameItem[i].solidArea.y = gamePanel.gameItem[i].solidAreaDefualtY;
        }
        
      }
      return index;
    }
    
    private int itemIsColliding(int i, Entity entity, boolean player, int index) {
      if(entity.hitBoxForMovement.intersects(gamePanel.gameItem[i].solidArea)) {
        if(gamePanel.gameItem[i].collision == true) {
          entity.collisionOn = true;
        }
        if(player == true) {
          index = i;
        }
      }
      return index;
    }
  }
  
  