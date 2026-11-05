"""
Game orchestration module for the tank battle game.

This module handles the main game loop and coordinates between
different game components like tank, projectile, collision detection,
and state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """
    Main game class that orchestrates the tank battle game.
    
    This class manages the game lifecycle, including initialization,
    game loop execution, and cleanup.
    """

    def __init__(
        self,
        tank: Optional[Tank] = None,
        projectile: Optional[Projectile] = None,
        collision: Optional[Collision] = None,
        state: Optional[State] = None
    ) -> None:
        """
        Initialize the game with optional components.
        
        Args:
            tank: Tank instance (optional)
            projectile: Projectile instance (optional)
            collision: Collision instance (optional)
            state: State instance (optional)
        """
        self._tank = tank or Tank()
        self._projectile = projectile or Projectile()
        self._collision = collision or Collision()
        self._state = state or State()

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result or status.
        """
        # Initialize game state
        self._state.initialize()
        
        # Main game loop
        while not self._state.is_game_over():
            # Update tank movement
            self._tank.move()
            
            # Handle tank firing
            self._tank.fire()
            
            # Update projectile movement
            self._projectile.move()
            
            # Handle projectile interactions
            self._projectile.interact()
            
            # Detect collisions
            collision_result = self._collision.detect(
                self._tank, 
                self._projectile
            )
            
            # Update game state based on collision and other factors
            self._state.update(collision_result)
            
        return self._state.get_game_status()