package no.uib.inf101.ImpossibleClimb.Interfaces.Game;

/**
* The `ItemPlacerInterface` defines the contract for placing items in the game world.
* Implementing classes should provide the logic for determining how and where items
* are placed within the game environment.
*/
public interface ItemPlacerInterface {
  
  /**
  * Places items in the game world.
  * This method should contain the logic for placing items in the appropriate
  * positions based on the game's rules and current state. Implementing classes
  * should decide what types of items to place, how many, and where they should be located.
  */
  void placeItem();
}
