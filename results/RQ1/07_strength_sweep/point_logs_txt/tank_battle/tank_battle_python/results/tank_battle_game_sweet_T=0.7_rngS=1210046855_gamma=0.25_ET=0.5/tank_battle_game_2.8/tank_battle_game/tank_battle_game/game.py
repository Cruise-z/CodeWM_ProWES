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
    
    This class manages the game state, coordinates interactions between
    game entities, and controls the game loop.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Creates instances of all required game components with default settings.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> str:
        """
        Execute the main game loop.
        
        This method orchestrates the game flow by calling the appropriate
        methods on game components in the correct order.
        
        Returns:
            str: A message indicating the game has finished running.
        """
        # Move the tank
        self._tank.move()
        
        # Fire projectile from tank
        self._tank.fire()
        
        # Move the projectile
        self._projectile.move()
        
        # Interact with environment (e.g., hit targets)
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()
        
        return "Game loop executed successfully"