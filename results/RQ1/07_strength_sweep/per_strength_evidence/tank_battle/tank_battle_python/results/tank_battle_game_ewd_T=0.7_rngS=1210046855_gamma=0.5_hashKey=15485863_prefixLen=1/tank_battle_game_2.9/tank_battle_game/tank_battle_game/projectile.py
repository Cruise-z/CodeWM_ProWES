"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile
movement and interaction behaviors within the game.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """
    Projectile domain entity representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with other game objects.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: Initial x-coordinate of the projectile (default: 0.0)
            y: Initial y-coordinate of the projectile (default: 0.0)
            direction: Direction of travel in degrees (default: 0.0)
            speed: Speed of the projectile (default: 1.0)
        """
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        self._speed: float = speed
        self._is_active: bool = True
        
    def move(self) -> None:
        """
        Move the projectile based on its direction and speed.
        """
        # Simple movement logic - in a real implementation this would involve
        # trigonometric calculations based on direction
        self._x += self._speed * 0.1  # Simplified movement calculation
        self._y += self._speed * 0.1  # Simplified movement calculation
        
    def interact(self, tank: Tank) -> None:
        """
        Handle interaction between projectile and a tank.
        
        Args:
            tank: The tank that the projectile interacts with
        """
        # Simple interaction - in a real implementation this would involve
        # damage calculation, tank state changes, etc.
        pass
        
    def get_distance_to(self, other_x: float, other_y: float) -> float:
        """
        Calculate the Euclidean distance to another point.
        
        Args:
            other_x: X coordinate of the other point
            other_y: Y coordinate of the other point
            
        Returns:
            float: Distance to the other point
        """
        dx = self._x - other_x
        dy = self._y - other_y
        return (dx ** 2 + dy ** 2) ** 0.5
        
    @property
    def x(self) -> float:
        """
        Get the projectile's x-coordinate.
        
        Returns:
            float: Current x-coordinate
        """
        return self._x
        
    @property
    def y(self) -> float:
        """
        Get the projectile's y-coordinate.
        
        Returns:
            float: Current y-coordinate
        """
        return self._y
        
    @property
    def direction(self) -> float:
        """
        Get the projectile's direction.
        
        Returns:
            float: Current direction in degrees
        """
        return self._direction
        
    @property
    def speed(self) -> float:
        """
        Get the projectile's speed.
        
        Returns:
            float: Current speed
        """
        return self._speed
        
    @property
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if projectile is active, False otherwise
        """
        return self._is_active
        
    @is_active.setter
    def is_active(self, value: bool) -> None:
        """
        Set the projectile's active status.
        
        Args:
            value: New active status
        """
        self._is_active = value