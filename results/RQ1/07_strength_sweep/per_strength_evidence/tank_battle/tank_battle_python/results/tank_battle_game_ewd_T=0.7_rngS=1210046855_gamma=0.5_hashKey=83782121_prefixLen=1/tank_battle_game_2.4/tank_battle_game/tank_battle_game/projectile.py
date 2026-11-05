"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction with other game objects.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, speed: float = 5.0) -> None:
        """Initialize a projectile with position and speed.
        
        Args:
            x: Initial x-coordinate of the projectile
            y: Initial y-coordinate of the projectile
            speed: Speed of the projectile movement
        """
        self._x = x
        self._y = y
        self._speed = speed
        self._active = True
        
    def move(self, dx: float = 0.0, dy: float = 1.0) -> None:
        """Move the projectile by the given displacement.
        
        Args:
            dx: Change in x-coordinate
            dy: Change in y-coordinate
        """
        self._x += dx * self._speed
        self._y += dy * self._speed
        
    def interact(self, target: Tank) -> bool:
        """Interact with a target tank (e.g., cause damage).
        
        Args:
            target: Tank to interact with
            
        Returns:
            True if interaction was successful, False otherwise
        """
        # Simple distance-based interaction check
        tank_x, tank_y = target.get_position()
        distance_squared = (self._x - tank_x)**2 + (self._y - tank_y)**2
        
        # If close enough, interact (damage the tank)
        if distance_squared < 25:  # Threshold squared distance
            target.take_damage(25)
            self._active = False
            return True
        return False
        
    def get_position(self) -> tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            Tuple of (x, y) coordinates
        """
        return (self._x, self._y)
        
    def is_active(self) -> bool:
        """Check if the projectile is still active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active