"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
different game components like tank, projectile, collision detection,
and state management.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the game flow."""
    
    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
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
        
        This method orchestrates the sequence of operations in each game tick,
        including updating tank movements, projectile behavior, collision detection,
        and state updates.
        """
        # In a real implementation, this would contain the actual game loop
        # with proper timing and event handling
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update()