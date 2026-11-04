"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Tank entity class representing a player-controlled tank.
    
    This class handles tank movement, firing mechanics, and related state.
    """
    
    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self._x: float = 0.0
        self._y: float = 0.0
        self._angle: float = 0.0
        self._can_fire_flag: bool = True
        self._fire_cooldown: int = 0
        self._max_fire_cooldown: int = 10
        
    def move(self) -> None:
        """
        Move the tank.
        
        This method updates the tank's position based on its current direction.
        In a full implementation, this would handle input-based movement.
        """
        # For now, we'll just simulate movement
        self._x += 1.0
        self._y += 1.0
        
        # Update cooldown
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1
        else:
            self._can_fire_flag = True
    
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if tank can fire, False otherwise.
        """
        return self._can_fire_flag
    
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: The fired projectile, or None if cannot fire.
        """
        if not self._can_fire_flag:
            return None
            
        # Create and return a new projectile
        projectile = Projectile(self._x, self._y, self._angle)
        
        # Reset firing state
        self._can_fire_flag = False
        self._fire_cooldown = self._max_fire_cooldown
        
        return projectile