"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between different
game components such as tanks, projectiles, collision detection, and game state.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the tank battle game."""

    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Creates instances of tank, projectile, collision detector, and state manager.
        """
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method coordinates the game execution by calling the appropriate
        methods on game components in the correct order.
        """
        # Move the tank
        self._tank.move()
        
        # Fire projectile if needed
        if self._tank.can_fire():
            self._projectile = self._tank.fire()
        
        # Move the projectile if it exists
        if self._projectile is not None:
            self._projectile.move()
            
            # Check for collisions
            if self._collision.detect(self._projectile, self._tank):
                self._projectile.interact()
                
        # Update game state
        self._state.update()