"""
Game orchestration module for the tank battle game.

This module implements the main game lifecycle, coordinating between
tank, projectile, collision detection, and state management components.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the tank battle game lifecycle."""
    
    def __init__(self) -> None:
        """
        Initialize the game with all required components.
        
        Sets up the tank, projectile, collision detector, and state manager.
        """
        self._tank: Tank = Tank()
        self._projectile: Optional[Projectile] = None
        self._collision: Collision = Collision()
        self._state: State = State()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game flow by:
        1. Moving the tank
        2. Firing projectiles (if applicable)
        3. Moving projectiles
        4. Detecting collisions
        5. Updating game state
        """
        # Move the tank
        self._tank.move()
        
        # Fire projectile if tank is ready
        if self._tank.can_fire():
            self._projectile = self._tank.fire()
        
        # Move projectile if exists
        if self._projectile:
            self._projectile.move()
            
            # Interact with environment
            self._projectile.interact()
            
            # Check for collisions
            collision_result = self._collision.detect(
                self._tank, 
                self._projectile
            )
            
            # Update game state based on collision
            self._state.update(collision_result)
            
            # Remove projectile if it's no longer active
            if not self._projectile.is_active():
                self._projectile = None