package no.uib.inf101.ImpossibleClimb.Game;

import no.uib.inf101.ImpossibleClimb.Interfaces.Game.ItemPlacerInterface;
import no.uib.inf101.ImpossibleClimb.Items.BigCheeseItem;
import no.uib.inf101.ImpossibleClimb.Items.Castle;
import no.uib.inf101.ImpossibleClimb.Items.CheeseItem;
import no.uib.inf101.ImpossibleClimb.Items.Spike;
import no.uib.inf101.ImpossibleClimb.Items.VictoryThropy;

public class ItemPlacer implements ItemPlacerInterface{
  
  GamePanel gamePanel;
  
  public ItemPlacer(GamePanel gamePanel) {
    this.gamePanel = gamePanel;
  }
  
  public void placeItem() {
    gamePanel.gameItem[0] = new BigCheeseItem();
    gamePanel.gameItem[0].worldX = 0 * GamePanel.TILESIZE;
    gamePanel.gameItem[0].worldY = 28 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[1] = new BigCheeseItem();
    gamePanel.gameItem[1].worldX = 14 * GamePanel.TILESIZE;
    gamePanel.gameItem[1].worldY = 54 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[2] = new BigCheeseItem();
    gamePanel.gameItem[2].worldX = 10 * GamePanel.TILESIZE;
    gamePanel.gameItem[2].worldY = 14 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[32] = new BigCheeseItem();
    gamePanel.gameItem[32].worldX = 8 * GamePanel.TILESIZE;
    gamePanel.gameItem[32].worldY = 24 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[33] = new Castle();
    gamePanel.gameItem[33].worldX = 0 * GamePanel.TILESIZE;
    gamePanel.gameItem[33].worldY = 6 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[3] = new VictoryThropy();
    gamePanel.gameItem[3].worldX = 3 * GamePanel.TILESIZE;
    gamePanel.gameItem[3].worldY = 9 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[4] = new Spike();
    gamePanel.gameItem[4].worldX = 9 * GamePanel.TILESIZE;
    gamePanel.gameItem[4].worldY = 46 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[5] = new Spike();
    gamePanel.gameItem[5].worldX = 0 * GamePanel.TILESIZE;
    gamePanel.gameItem[5].worldY = 30 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[6] = new Spike();
    gamePanel.gameItem[6].worldX = 8 * GamePanel.TILESIZE;
    gamePanel.gameItem[6].worldY = 32 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[7] = new Spike();
    gamePanel.gameItem[7].worldX = 0 * GamePanel.TILESIZE;
    gamePanel.gameItem[7].worldY = 20 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[8] = new Spike();
    gamePanel.gameItem[8].worldX = 2 * GamePanel.TILESIZE;
    gamePanel.gameItem[8].worldY = 20 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[9] = new Spike();
    gamePanel.gameItem[9].worldX = 6 * GamePanel.TILESIZE;
    gamePanel.gameItem[9].worldY = 19 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[10] = new CheeseItem();
    gamePanel.gameItem[10].worldX = 9 * GamePanel.TILESIZE;
    gamePanel.gameItem[10].worldY = 59 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[11] = new CheeseItem();
    gamePanel.gameItem[11].worldX = 5 * GamePanel.TILESIZE;
    gamePanel.gameItem[11].worldY = 56 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[12] = new CheeseItem();
    gamePanel.gameItem[12].worldX = 1 * GamePanel.TILESIZE;
    gamePanel.gameItem[12].worldY = 54 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[13] = new CheeseItem();
    gamePanel.gameItem[13].worldX = 7 * GamePanel.TILESIZE;
    gamePanel.gameItem[13].worldY = 50 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[14] = new CheeseItem();
    gamePanel.gameItem[14].worldX = 8 * GamePanel.TILESIZE;
    gamePanel.gameItem[14].worldY = 46 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[15] = new CheeseItem();
    gamePanel.gameItem[15].worldX = 14 * GamePanel.TILESIZE;
    gamePanel.gameItem[15].worldY = 42 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[16] = new CheeseItem();
    gamePanel.gameItem[16].worldX = 9 * GamePanel.TILESIZE;
    gamePanel.gameItem[16].worldY = 40 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[17] = new CheeseItem();
    gamePanel.gameItem[17].worldX = 10 * GamePanel.TILESIZE;
    gamePanel.gameItem[17].worldY = 40 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[18] = new CheeseItem();
    gamePanel.gameItem[18].worldX = 10 * GamePanel.TILESIZE;
    gamePanel.gameItem[18].worldY = 35 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[19] = new CheeseItem();
    gamePanel.gameItem[19].worldX = 8 * GamePanel.TILESIZE;
    gamePanel.gameItem[19].worldY = 30 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[20] = new CheeseItem();
    gamePanel.gameItem[20].worldX = 7 * GamePanel.TILESIZE;
    gamePanel.gameItem[20].worldY = 23 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[21] = new CheeseItem();
    gamePanel.gameItem[21].worldX = 7 * GamePanel.TILESIZE;
    gamePanel.gameItem[21].worldY = 22 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[22] = new CheeseItem();
    gamePanel.gameItem[22].worldX = 3 * GamePanel.TILESIZE;
    gamePanel.gameItem[22].worldY = 29 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[23] = new CheeseItem();
    gamePanel.gameItem[23].worldX = 13 * GamePanel.TILESIZE;
    gamePanel.gameItem[23].worldY = 26 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[24] = new CheeseItem();
    gamePanel.gameItem[24].worldX = 14 * GamePanel.TILESIZE;
    gamePanel.gameItem[24].worldY = 26 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[25] = new CheeseItem();
    gamePanel.gameItem[25].worldX = 1 * GamePanel.TILESIZE;
    gamePanel.gameItem[25].worldY = 20 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[26] = new CheeseItem();
    gamePanel.gameItem[26].worldX = 4 * GamePanel.TILESIZE;
    gamePanel.gameItem[26].worldY = 18 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[27] = new CheeseItem();
    gamePanel.gameItem[27].worldX = 1 * GamePanel.TILESIZE;
    gamePanel.gameItem[27].worldY = 14 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[28] = new CheeseItem();
    gamePanel.gameItem[28].worldX = 0 * GamePanel.TILESIZE;
    gamePanel.gameItem[28].worldY = 14 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[29] = new CheeseItem();
    gamePanel.gameItem[29].worldX = 3 * GamePanel.TILESIZE;
    gamePanel.gameItem[29].worldY = 38 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[30] = new CheeseItem();
    gamePanel.gameItem[30].worldX = 10 * GamePanel.TILESIZE;
    gamePanel.gameItem[30].worldY = 17 * GamePanel.TILESIZE;
    
    gamePanel.gameItem[31] = new CheeseItem();
    gamePanel.gameItem[31].worldX = 13 * GamePanel.TILESIZE;
    gamePanel.gameItem[31].worldY = 18 * GamePanel.TILESIZE;
  }
}

