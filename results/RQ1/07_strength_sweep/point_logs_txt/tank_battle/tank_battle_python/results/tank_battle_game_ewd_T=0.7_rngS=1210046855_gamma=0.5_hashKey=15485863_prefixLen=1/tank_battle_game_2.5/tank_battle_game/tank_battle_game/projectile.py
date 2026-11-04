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
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 5.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: Initial x-coordinate of the projectile (default: 0.0)
            y: Initial y-coordinate of the projectile (default: 0.0)
            direction: Direction of travel in degrees (default: 0.0)
            speed: Speed of the projectile (default: 5.0)
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._speed = speed
        self._is_active = True
        
    def move(self) -> None:
        """
        Move the projectile based on its direction and speed.
        
        Updates the projectile's position according to its current direction
        and speed. In a real implementation, this would involve trigonometric
        calculations.
        """
        # Simple movement logic - moving straight up (positive y direction)
        # In a real game, this would use direction and speed for proper movement
        self._y += self._speed
        
    def interact(self, other_object: object) -> bool:
        """
        Handle interaction with another game object.
        
        Args:
            other_object: The object to interact with
            
        Returns:
            bool: True if interaction was successful, False otherwise
        """
        # Simple interaction - in a real implementation, this would check
        # for collision with the other object and handle appropriate responses
        # For now, we'll just mark this projectile as inactive when interacting
        self._is_active = False
        return True
        
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if the projectile is active, False if it's been destroyed
        """
        return self._is_active
        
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