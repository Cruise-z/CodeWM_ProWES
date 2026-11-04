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
            direction: Firing direction in degrees (default: 0.0)
            speed: Movement speed of the projectile (default: 5.0)
        """
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        self._speed: float = speed
        self._is_active: bool = True
        
    def move(self) -> None:
        """
        Move the projectile based on its direction and speed.
        
        Updates the projectile's position according to its movement vector.
        """
        # Simple movement implementation - in a real game this would involve
        # trigonometric calculations based on direction
        self._y += self._speed
        
    def interact(self, tank: Tank) -> bool:
        """
        Handle interaction with a tank.
        
        Args:
            tank: The tank to interact with
            
        Returns:
            bool: True if interaction was successful, False otherwise
        """
        # Simple interaction - in a real game this would involve more complex logic
        # such as damage calculation, tank state changes, etc.
        return True
        
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: Current (x, y) position
        """
        return (self._x, self._y)
        
    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            bool: True if the projectile is active, False if it should be removed
        """
        return self._is_active
        
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        Marks the projectile as inactive so it can be removed from the game.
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
        Get the projectile's firing direction.
        
        Returns:
            float: Current direction in degrees
        """
        return self._direction
        
    @property
    def speed(self) -> float:
        """
        Get the projectile's movement speed.
        
        Returns:
            float: Current speed
        """
        return self._speed