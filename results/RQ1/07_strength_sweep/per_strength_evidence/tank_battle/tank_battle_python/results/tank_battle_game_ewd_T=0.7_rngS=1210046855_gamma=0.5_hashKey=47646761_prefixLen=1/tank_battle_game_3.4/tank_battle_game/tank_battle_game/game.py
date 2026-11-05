"""
Game orchestration module for the tank battle game.

This module handles the overall game lifecycle, including initializing
game components and running the main game loop.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates all game components.
    
    This class manages the game state, tank, projectiles, collision detection,
    and game updates throughout the game lifecycle.
    """

    def __init__(self) -> None:
        """Initialize the game with default components."""
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A status message indicating the game result.
        """
        # Initialize game state
        self._state.initialize()
        
        # Main game loop
        while not self._state.is_game_over():
            # Update tank movement
            self._tank.move()
            
            # Handle tank firing
            if self._tank.can_fire():
                self._projectile = self._tank.fire()
            
            # Update projectile movement
            if self._projectile:
                self._projectile.move()
                
                # Check for collisions
                if self._collision.detect(self._projectile, self._tank):
                    self._projectile.interact()
                
                # Remove projectile if it's no longer active
                if not self._projectile.is_active():
                    self._projectile = None
            
            # Update game state
            self._state.update()
        
        return "Game Over"