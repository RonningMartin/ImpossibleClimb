package no.uib.inf101.ImpossibleClimb.View;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.awt.Graphics2D;

import no.uib.inf101.ImpossibleClimb.Inf101Graphics;
import no.uib.inf101.ImpossibleClimb.Game.GamePanel;
import no.uib.inf101.ImpossibleClimb.Interfaces.View.BlockHandlerInterface;

public class BlockHandler implements BlockHandlerInterface {
  
  private GamePanel gamePanel;
  public Block[] block;
  public int stageBlocks[][];
  public static final int MARGIN = 32;
  
  public BlockHandler(GamePanel gamePanel) {
    
    this.gamePanel = gamePanel;
    stageBlocks = new int[GamePanel.STAGECOL][GamePanel.STAGEROW];
    
    block = new Block[22];
    
    getBlockImage();
    generateStage("/Stages/Stage1.txt");
  }

  private void generateStage(String file) {
    
    try {
      InputStream is = getClass().getResourceAsStream(file);
      BufferedReader bReader = new BufferedReader(new InputStreamReader(is));
      
      int row = 0;
      
      // Read each line from the input file
      String lineFromStage;
      while ((lineFromStage = bReader.readLine()) != null && row < GamePanel.STAGEROW) {
        String[] numbers = lineFromStage.trim().split("\\s+");
        
        // Check if the length of the line matches the number of stageCols
        if (numbers.length != GamePanel.STAGECOL) {
          throw new IllegalArgumentException("Invalid number of columns in the input file at row " + row);
        }
        
        // Parse each value and store it in the stageBlocks array
        for (int col = 0; col < GamePanel.STAGECOL; col++) {
          int num = Integer.parseInt(numbers[col]);
          stageBlocks[col][row] = num;
        }
        
        // Increment the row counter after processing each line
        row++;
      }
      
      // Check if we read fewer rows than stageRows
      if (row < GamePanel.STAGEROW) {
        throw new IllegalArgumentException("Input file contains fewer rows than expected: " + row);
      }
      
      bReader.close();
    } catch (Exception e) {
      e.printStackTrace();
    } 
    
  }
  private void getBlockImage() {
    
    block[7] = new Block();
    block[7].image = Inf101Graphics.loadImageFromResources("/Blocks/grass0.png");
    block[7].collision = true;
    
    
    block[3] = new Block();
    block[3].image = Inf101Graphics.loadImageFromResources("/Blocks/Grass1.png");
    block[3].collision = true;
    
    block[4] = new Block();
    block[4].image = Inf101Graphics.loadImageFromResources("/Blocks/Grass2.png");
    block[4].collision = true;
    
    block[5] = new Block();
    block[5].image = Inf101Graphics.loadImageFromResources("/Blocks/Grass3.png");
    block[5].collision = true;
    
    block[14] = new Block();
    block[14].image = Inf101Graphics.loadImageFromResources("/Blocks/Grass4.png");
    block[14].collision = true;
    
    block[0] = new Block();
    block[0].image = Inf101Graphics.loadImageFromResources("/Blocks/background/Sky1.png");
    
    block[1] = new Block();
    block[1].image = Inf101Graphics.loadImageFromResources("/Blocks/background/Sky2.png");
    
    block[2] = new Block();
    block[2].image = Inf101Graphics.loadImageFromResources("/Blocks/background/Sky3.png");
    
    block[6] = new Block();
    block[6].image = Inf101Graphics.loadImageFromResources("/Blocks/transparent.png");
    block[6].collision = true;
    
    block[8] = new Block();
    block[8].image = Inf101Graphics.loadImageFromResources("/Blocks/Background/dirtPillar.png");
    
    block[9] = new Block();
    block[9].image = Inf101Graphics.loadImageFromResources("/Blocks/Background/dirtleft.png");
    
    block[10] = new Block();
    block[10].image = Inf101Graphics.loadImageFromResources("/Blocks/Background/dirtright.png");
    
    block[11] = new Block();
    block[11].image = Inf101Graphics.loadImageFromResources("/Blocks/Background/dirt1.png");
    
    block[12] = new Block();
    block[12].image = Inf101Graphics.loadImageFromResources("/Blocks/Background/dirtPillarTop1.png");
    block[12].collision = true;
    
    block[13] = new Block();
    block[13].image = Inf101Graphics.loadImageFromResources("/Blocks/Background/dirtPillarTop2.png");
    block[13].collision = true;
    
    block[14] = new Block();
    block[14].image = Inf101Graphics.loadImageFromResources("/Blocks/Cloud1.png");
    block[14].collision = true;
    
    block[15] = new Block();
    block[15].image = Inf101Graphics.loadImageFromResources("/Blocks/CloudLeft.png");
    block[15].collision = true;
    
    block[16] = new Block();
    block[16].image = Inf101Graphics.loadImageFromResources("/Blocks/CloudRight.png");
    block[16].collision = true;
    
    block[17] = new Block();
    block[17].image = Inf101Graphics.loadImageFromResources("/Blocks/Cage.png");
    block[17].collision = true;
    
    block[18] = new Block();
    block[18].image = Inf101Graphics.loadImageFromResources("/Blocks/Platform1.png");
    block[18].collision = true;
    
    block[19] = new Block();
    block[19].image = Inf101Graphics.loadImageFromResources("/Blocks/Platform2.png");
    block[19].collision = true;
    
    block[20] = new Block();
    block[20].image = Inf101Graphics.loadImageFromResources("/Blocks/Vine1.png");
    block[20].collision = true;
    
    block[21] = new Block();
    block[21].image = Inf101Graphics.loadImageFromResources("/Blocks/background/Vine2.png");
    
  } 
  @Override
  public void drawBlock(Graphics2D g2) {
    
    int stageCol = 0;
    int stageRow = 0;
    
    
    while (stageCol < GamePanel.STAGECOL && stageRow < GamePanel.STAGEROW) {
      
      int blocksNum = stageBlocks[stageCol][stageRow];
      
      int stageX = stageCol * GamePanel.TILESIZE;
      int stageY = stageRow * GamePanel.TILESIZE;
      int screenY = stageY + MARGIN - gamePanel.player.worldY + gamePanel.player.screenViewX;
      
      //Only render the blocks that is vissible on X level.
      if(stageX + GamePanel.TILESIZE > gamePanel.player.worldX - gamePanel.player.screenViewX* 3 &&
      stageX - GamePanel.TILESIZE < gamePanel.player.worldX + gamePanel.player.screenViewX * 3
      ){
        
        g2.drawImage(block[blocksNum].image, stageX, screenY, GamePanel.TILESIZE, GamePanel.TILESIZE, null);
      }
      
      stageCol++; 
      
      if(stageCol == GamePanel.STAGEROW) {
        stageCol = 0;
        stageRow++;
      }
    }
  }
}






