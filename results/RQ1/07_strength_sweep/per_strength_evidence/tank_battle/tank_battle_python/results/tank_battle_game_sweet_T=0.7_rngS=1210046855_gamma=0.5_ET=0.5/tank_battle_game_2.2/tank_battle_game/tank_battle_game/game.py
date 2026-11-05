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
    game entities, and controls the main game loop.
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
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game flow by calling the appropriate
        methods on the game components in the correct order.
        """
        # Move the tank
        self._tank.move()
        
        # Fire projectile from tank
        self._tank.fire()
        
        # Move the projectile
        self._projectile.move()
        
        # Interact with environment (e.g., hit walls)
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()