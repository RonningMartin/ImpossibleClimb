package no.uib.inf101.ImpossibleClimb.Interfaces.Game;

import no.uib.inf101.ImpossibleClimb.Entity.Entity;

/**
* This interface defines methods for checking entities in a 2D tile-based environment.
*/
public interface CollisionHandlerInterface {

   

  /**
  * Checks the tile properties for the specified entity.
  *
  * This method should verify the properties of the tile the entity is currently located on,
  * such as its type, collision status, or other characteristics that could affect the entity's behavior.
  *
  * @param entity The entity to be checked. This parameter cannot be null.
  */
  void checkTile(Entity entity);

  /**
  * Checks the gravity effects on the specified entity based on the tile it is located on.
  *
  * This method should verify how gravity affects the entity depending on the tile type
  * it is located on, and adjust the entity's behavior accordingly.
  *
  * @param entity The entity to be checked. This parameter cannot be null.
  */
  void checkTileGravity(Entity entity);
  
  /**
  * Checks if there is an item at the entity's location and optionally handles it for a player.
  *
  * This method should verify if there is an item at the entity's current location,
  * and if so, it should optionally handle the item differently depending on whether the entity is a player.
  *
  * @param entity The entity to be checked. This parameter cannot be null.
  * @param player A boolean flag indicating whether the entity is a player.
  *               If true, the method should handle the item differently.
  * @return An integer representing the status or outcome of the check, such as a unique ID for the item.
  */
  int checkItem(Entity entity, boolean player);
}
