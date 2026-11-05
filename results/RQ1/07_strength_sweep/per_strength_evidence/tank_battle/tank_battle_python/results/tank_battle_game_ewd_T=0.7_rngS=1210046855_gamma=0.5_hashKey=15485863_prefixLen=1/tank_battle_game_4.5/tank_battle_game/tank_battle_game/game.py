"""
Game orchestration module for the tank battle game.

This module implements the main game lifecycle and coordinates
between different game components like tanks, projectiles,
collision detection, and state management.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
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
        
        This method orchestrates the game flow by calling the appropriate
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
            
            # Interact with environment (e.g., hit targets)
            self._projectile.interact()
        
        # Detect collisions
        if self._projectile is not None:
            collision_result = self._collision.detect(
                self._tank, 
                self._projectile
            )
            
            # Update game state based on collision
            self._state.update(collision_result)
            
        # Handle projectile destruction after collision
        if self._projectile is not None and self._projectile.is_destroyed():
            self._projectile = None