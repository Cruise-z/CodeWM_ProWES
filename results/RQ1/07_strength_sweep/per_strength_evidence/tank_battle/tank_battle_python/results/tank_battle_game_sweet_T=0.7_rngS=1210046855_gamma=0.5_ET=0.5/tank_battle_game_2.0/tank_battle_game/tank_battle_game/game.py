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
        
        Creates instances of all required game components with default values.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> str:
        """
        Execute the main game loop.
        
        This method orchestrates the sequence of operations for each frame
        of the game, including updating tank movement, handling projectile
        actions, detecting collisions, and updating game state.
        
        Returns:
            str: A message indicating the game is running.
        """
        # Move the tank
        self._tank.move()
        
        # Fire projectile (if applicable)
        self._tank.fire()
        
        # Move the projectile
        self._projectile.move()
        
        # Interact with environment
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()
        
        return "Game running"