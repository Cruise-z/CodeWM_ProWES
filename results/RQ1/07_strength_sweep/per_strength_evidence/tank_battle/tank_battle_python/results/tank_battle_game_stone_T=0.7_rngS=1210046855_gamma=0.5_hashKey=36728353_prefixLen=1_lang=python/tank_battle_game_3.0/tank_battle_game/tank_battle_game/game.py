"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, coordinating between
different game components such as tanks, projectiles, collision detection,
and game state management.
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
        
        This method orchestrates the sequence of operations that make up
        a single iteration of the game loop, including updating tank
        movement, handling firing, moving projectiles, detecting collisions,
        and updating the game state.
        """
        # Move the tank
        self._tank.move()
        
        # Handle tank firing
        self._tank.fire()
        
        # Move the projectile
        self._projectile.move()
        
        # Handle projectile interactions
        self._projectile.interact()
        
        # Detect collisions
        self._collision.detect()
        
        # Update game state
        self._state.update()