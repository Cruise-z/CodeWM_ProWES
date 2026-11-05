"""
Game orchestration module for the tank battle game.

This module manages the overall game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates the tank battle game.
    
    This class handles the game loop and coordinates all game components.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Creates instances of Tank, Projectile, Collision, and State
        to manage the game state and interactions.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method executes the core game logic in a continuous loop,
        handling tank movement, firing, projectile updates, collision
        detection, and state updates.
        """
        # Game loop
        while True:
            # Update tank movement
            self._tank.move()
            
            # Handle tank firing
            self._tank.fire()
            
            # Update projectile movement
            self._projectile.move()
            
            # Handle projectile interactions
            self._projectile.interact()
            
            # Detect collisions
            self._collision.detect()
            
            # Update game state
            self._state.update()
            
            # Break condition (for testing purposes)
            # In a real implementation, this would be based on game conditions
            break