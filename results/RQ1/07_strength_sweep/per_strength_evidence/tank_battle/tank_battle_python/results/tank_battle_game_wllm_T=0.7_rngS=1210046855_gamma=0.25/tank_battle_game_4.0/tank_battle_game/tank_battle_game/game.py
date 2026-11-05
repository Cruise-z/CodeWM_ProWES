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
    """Orchestrates the tank battle game by managing all game components."""
    
    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """Run the main game loop.
        
        This method coordinates the game's execution flow:
        - Update tank movement
        - Handle tank firing
        - Move projectiles
        - Detect collisions
        - Update game state
        """
        # In a real implementation, this would contain a proper game loop
        # with continuous updates and rendering
        
        # Example of orchestrated calls based on the design
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update()