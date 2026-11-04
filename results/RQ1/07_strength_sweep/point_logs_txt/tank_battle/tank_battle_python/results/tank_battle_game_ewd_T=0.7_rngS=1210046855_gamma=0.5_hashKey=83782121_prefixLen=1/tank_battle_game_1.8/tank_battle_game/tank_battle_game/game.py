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
    """Main game class that orchestrates the game flow."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Creates instances of Tank, Projectile, Collision, and State
        to manage the game state and behavior.
        """
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game by calling
        the appropriate methods on game components in the correct order.
        """
        # Initialize game state
        self._state.update()
        
        # Handle tank movement
        self._tank.move()
        
        # Handle tank firing (if needed)
        if self._tank.can_fire():
            self._projectile = self._tank.fire()
            
        # Handle projectile movement and interaction
        if self._projectile:
            self._projectile.move()
            self._projectile.interact()
            
        # Detect collisions
        if self._projectile:
            collision_result = self._collision.detect(
                self._tank, 
                self._projectile
            )
            if collision_result:
                # Handle collision effects
                self._state.update()
                
        # Update game state
        self._state.update()