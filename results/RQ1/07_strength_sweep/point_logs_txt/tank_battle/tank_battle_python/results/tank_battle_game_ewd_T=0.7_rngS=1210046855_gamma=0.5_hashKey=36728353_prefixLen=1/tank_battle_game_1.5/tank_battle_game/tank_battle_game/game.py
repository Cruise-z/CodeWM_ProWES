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
    """Orchestrates the tank battle game lifecycle."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Sets up the tank, projectile, collision detector, and state manager.
        """
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the sequence of operations in each game tick,
        including tank movement, firing, projectile movement, collision detection,
        and state updates.
        """
        # In a real implementation, this would contain the actual game loop
        # with timing control and event handling
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update()