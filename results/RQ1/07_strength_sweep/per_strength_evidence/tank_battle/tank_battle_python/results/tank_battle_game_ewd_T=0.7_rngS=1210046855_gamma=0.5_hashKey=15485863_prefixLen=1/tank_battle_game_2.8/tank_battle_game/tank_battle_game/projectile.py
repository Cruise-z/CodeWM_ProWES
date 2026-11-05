"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction behaviors within the game.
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
        
    def interact(self, tank: Tank) -> bool:
        """
        Handle interaction with a tank.
        
        Args:
            tank: The tank to interact with
            
        Returns:
            bool: True if interaction was successful, False otherwise
        """
        # Simple interaction logic - in a real implementation this would involve
        # checking proximity and potentially damaging the tank
        return True
        
    def hit_target(self) -> None:
        """
        Mark the projectile as having hit a target.
        """
        self._is_active = False
        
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
            bool: True if the projectile is active, False if it has been destroyed
        """
        return self._is_active