"""
Game orchestration module for the tank battle game.

This module handles the main game lifecycle, coordinating between
tank, projectile, collision, and state management components.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates all game components."""
    
    def __init__(self) -> None:
        """
        Initialize the game with default components.
        
        Sets up the tank, projectile, collision detector, and game state.
        """
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method coordinates the game flow by moving the tank,
        handling firing, updating projectiles, detecting collisions,
        and updating game state.
        """
        # Move the tank
        self._tank.move()
        
        # Fire projectile if needed
        if self._tank.can_fire():
            self._projectile = self._tank.fire()
        
        # Move projectile if exists
        if self._projectile:
            self._projectile.move()
        
        # Interact with environment
        if self._projectile:
            self._projectile.interact()
        
        # Detect collisions
        if self._projectile:
            collision_result = self._collision.detect(
                self._tank, 
                self._projectile
            )
            if collision_result:
                self._projectile = None  # Remove projectile after collision
        
        # Update game state
        self._state.update()