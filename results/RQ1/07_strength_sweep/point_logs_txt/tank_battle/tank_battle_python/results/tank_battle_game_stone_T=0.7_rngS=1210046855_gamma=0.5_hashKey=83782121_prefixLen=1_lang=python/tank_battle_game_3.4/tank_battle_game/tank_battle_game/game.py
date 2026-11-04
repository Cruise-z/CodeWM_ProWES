"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
the different game components like tank, projectile, collision,
and state management.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Orchestrates the main game loop and coordinates game components."""
    
    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """Execute the main game loop.
        
        This method orchestrates the sequence of operations in each game tick,
        including updating tank movements, projectile actions, detecting collisions,
        and managing game state.
        """
        # In a real implementation, this would contain the main game loop
        # with continuous updates and rendering
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update()