"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile movement behavior and interactions
with the game environment, which are core domain entities in the game.
"""

from typing import Tuple
import math


class Projectile:
    """
    Projectile domain entity representing a bullet fired from a tank.
    
    This class encapsulates the projectile's position, direction, and behavior
    such as movement and interaction with environment elements.
    """
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default state.
        
        Sets up the projectile's initial state including position at (0, 0),
        direction facing upwards (0 degrees), and velocity.
        """
        self._position: Tuple[float, float] = (0.0, 0.0)
        self._direction: float = 0.0  # In degrees
        self._velocity: float = 5.0  # Units per tick
        self._active: bool = False  # Whether the projectile is currently in play
    
    def move(self) -> None:
        """
        Move the projectile forward in its current direction.
        
        Updates the projectile's position based on its current direction
        and velocity. Only moves if the projectile is active.
        """
        if not self._active:
            return
            
        x, y = self._position
        # Move by velocity units forward in the current direction
        rad = math.radians(self._direction)
        new_x = x + math.cos(rad) * self._velocity
        new_y = y + math.sin(rad) * self._velocity
        self._position = (new_x, new_y)
    
    def interact(self) -> None:
        """
        Handle interaction with environment elements.
        
        This method would typically check for collisions with walls,
        obstacles, or other game objects and respond accordingly.
        """
        # In a full implementation, this would check for collisions
        # with boundaries or other objects and potentially destroy
        # the projectile or change its behavior
        pass
    
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the projectile.
        """
        return self._position
    
    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the position of the projectile.
        
        Args:
            position: The new (x, y) coordinates for the projectile.
        """
        self._position = position
    
    def get_direction(self) -> float:
        """
        Get the current direction the projectile is traveling.
        
        Returns:
            float: The direction in degrees.
        """
        return self._direction
    
    def set_direction(self, direction: float) -> None:
        """
        Set the direction the projectile is traveling.
        
        Args:
            direction: The new direction in degrees.
        """
        self._direction = direction
    
    def get_velocity(self) -> float:
        """
        Get the current velocity of the projectile.
        
        Returns:
            float: The velocity in units per tick.
        """
        return self._velocity
    
    def set_velocity(self, velocity: float) -> None:
        """
        Set the velocity of the projectile.
        
        Args:
            velocity: The new velocity in units per tick.
        """
        self._velocity = velocity
    
    def is_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._active
    
    def activate(self) -> None:
        """
        Activate the projectile for movement.
        
        Marks the projectile as active so it can be moved and interacted with.
        """
        self._active = True
    
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        Marks the projectile as inactive so it won't be moved or interacted with.
        """
        self._active = False