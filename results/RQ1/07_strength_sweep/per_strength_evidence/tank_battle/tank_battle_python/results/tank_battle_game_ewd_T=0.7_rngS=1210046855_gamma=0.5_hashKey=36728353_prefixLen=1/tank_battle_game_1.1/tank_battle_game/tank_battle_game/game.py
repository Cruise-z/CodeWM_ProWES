"""
Game orchestration module for the tank battle game.

This module handles the main game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the tank battle game lifecycle."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Creates instances of tank, projectile, collision detector,
        and state manager.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method coordinates the execution of game logic including:
        - Tank movement
        - Tank firing
        - Projectile movement
        - Projectile interaction
        - Collision detection
        - Game state updates
        """
        # Example game loop logic
        # In a real implementation, this would contain actual game loop mechanics
        
        # Move the tank
        self._tank.move()
        
        # Fire projectile from tank
        self._tank.fire()
        
        # Move the projectile
        self._projectile.move()
        
        # Interact with environment
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()