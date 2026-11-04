"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
different game components like tank, projectile, collision detection,
and game state management.
"""

from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the tank battle game."""
    
    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank = Tank()
        self._projectile = Projectile()
        self._collision = Collision()
        self._state = State()
    
    def run(self) -> None:
        """Run the main game loop.
        
        This method orchestrates the sequence of operations in each game tick,
        including tank movement, firing, projectile movement, collision detection,
        and state updates.
        """
        # Example game loop - in a real implementation this would be more complex
        # and likely include timing, input handling, rendering, etc.
        self._tank.move()
        self._tank.fire()
        self._projectile.move()
        self._projectile.interact()
        self._collision.detect()
        self._state.update()