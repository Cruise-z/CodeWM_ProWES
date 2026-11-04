"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates the tank battle game.
    
    This class manages the game lifecycle, including initialization,
    game loop execution, and coordination between game components.
    """

    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Sets up the tank, projectile, collision detector, and game state
        with their default configurations.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()

    def run(self) -> str:
        """
        Execute the main game loop.
        
        This method coordinates the sequence of operations during a game
        cycle, including tank movement, firing, projectile updates,
        collision detection, and state updates.
        
        Returns:
            str: A message indicating the game is running.
        """
        # Move the tank
        self._tank.move()
        
        # Fire projectile from tank
        self._tank.fire()
        
        # Update projectile position
        self._projectile.move()
        
        # Handle projectile interactions
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()
        
        return "Game is running"


# Example usage (for testing purposes)
if __name__ == "__main__":
    game = Game()
    print(game.run())