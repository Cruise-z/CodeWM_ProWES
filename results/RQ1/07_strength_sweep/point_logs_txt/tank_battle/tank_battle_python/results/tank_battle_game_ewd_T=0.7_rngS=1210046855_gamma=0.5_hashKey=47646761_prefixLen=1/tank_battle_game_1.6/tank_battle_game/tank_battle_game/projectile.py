"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behaviors.
"""

from typing import Tuple, Optional
import math


class Projectile:
    """
    Projectile entity class representing a bullet fired by a tank.
    
    This class encapsulates the behavior of a projectile including movement and interaction with game elements.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize the projectile with position, direction, and speed.
        
        Args:
            position: Initial (x, y) coordinates of the projectile
            direction: Initial traveling direction in degrees (0 = right)
            speed: Speed of the projectile in units per tick
        """
        self._position = position
        self._direction = direction
        self._speed = speed
        self._active = True  # Whether the projectile is currently active
        
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        """
        if not self._active:
            return
            
        # Calculate movement vector based on direction
        rad = math.radians(self._direction)
        dx = math.cos(rad) * self._speed
        dy = math.sin(rad) * self._speed
        self._position = (
            self._position[0] + dx,
            self._position[1] + dy
        )
        
    def interact(self) -> None:
        """
        Handle interactions of the projectile with game elements.
        
        This method could be extended to handle collisions with tanks, walls, etc.
        For now, it just marks the projectile as inactive after moving.
        """
        if not self._active:
            return
            
        # Simple interaction: deactivate after one move cycle
        # In a more complex game, this might check for collisions
        self._active = False
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Current (x, y) coordinates of the projectile
        """
        return self._position
        
    def get_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active
        
    def set_active(self, active: bool) -> None:
        """
        Set the activity status of the projectile.
        
        Args:
            active: New activity status
        """
        self._active = active
        
    def reset(self, position: Tuple[float, float], direction: float) -> None:
        """
        Reset the projectile to a new position and direction.
        
        Args:
            position: New (x, y) coordinates
            direction: New traveling direction in degrees
        """
        self._position = position
        self._direction = direction
        self._active = True