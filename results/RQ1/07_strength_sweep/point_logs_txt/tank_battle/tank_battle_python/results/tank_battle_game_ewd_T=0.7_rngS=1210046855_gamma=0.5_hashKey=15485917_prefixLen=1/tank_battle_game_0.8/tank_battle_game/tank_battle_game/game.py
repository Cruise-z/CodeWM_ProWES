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

    This class manages the game state, coordinates between different
    game components, and controls the main game loop.
    """

    def __init__(self) -> None:
        """
        Initialize the game with default components.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()

    def run(self) -> str:
        """
        Run the main game loop.

        Returns:
            str: A message indicating the game is running.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll just demonstrate the orchestration
        
        # Move the tank
        self._tank.move()
        
        # Fire a projectile
        self._tank.fire(self._projectile)
        
        # Move the projectile
        self._projectile.move()
        
        # Check for collisions
        collision_detected = self._collision.detect(
            self._tank, 
            self._projectile
        )
        
        # Update game state based on collision
        self._state.update(collision_detected)
        
        return "Game is running"


# Example usage (for testing purposes)
if __name__ == "__main__":
    game = Game()
    print(game.run())