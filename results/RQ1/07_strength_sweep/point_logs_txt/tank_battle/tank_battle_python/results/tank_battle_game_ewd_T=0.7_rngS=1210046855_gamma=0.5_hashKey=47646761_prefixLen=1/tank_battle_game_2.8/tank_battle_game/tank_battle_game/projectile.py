"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.collision import Collision


class Projectile:
    """
    Projectile entity class representing a projectile fired by a tank.
    
    This class handles projectile movement, interaction with game elements,
    and related state management.
    """
    
    def __init__(self, x: float, y: float, angle: float) -> None:
        """
        Initialize the projectile with position and direction.
        
        Args:
            x: Initial x-coordinate of the projectile
            y: Initial y-coordinate of the projectile
            angle: Direction angle of the projectile in degrees
        """
        self._x: float = x
        self._y: float = y
        self._angle: float = angle
        self._speed: float = 5.0
        self._active: bool = True
        
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position according to its
        trajectory. In a full implementation, this would handle physics
        calculations and boundary checks.
        """
        # Simple movement based on angle (assuming 0 degrees is right)
        import math
        rad_angle = math.radians(self._angle)
        self._x += self._speed * math.cos(rad_angle)
        self._y += self._speed * math.sin(rad_angle)
        
    def interact(self) -> None:
        """
        Handle interaction when the projectile hits something.
        
        This method is called when a collision is detected with the projectile.
        It marks the projectile as inactive to indicate it should be removed.
        """
        self._active = False
        
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if projectile is active, False if it has been destroyed
        """
        return self._active
        
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: Current (x, y) coordinates
        """
        return (self._x, self._y)
        
    def get_angle(self) -> float:
        """
        Get the current direction angle of the projectile.
        
        Returns:
            float: Direction angle in degrees
        """
        return self._angle