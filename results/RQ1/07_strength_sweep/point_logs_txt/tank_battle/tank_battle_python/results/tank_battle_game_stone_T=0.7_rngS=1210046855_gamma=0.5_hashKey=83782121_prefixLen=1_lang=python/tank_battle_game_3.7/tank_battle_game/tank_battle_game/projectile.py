"""
Projectile entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple, Optional
import math


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 10.0) -> None:
        """Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X coordinate of the projectile's position (default: 0.0)
            y: Y coordinate of the projectile's position (default: 0.0)
            direction: Direction the projectile is traveling in degrees (default: 0.0)
            speed: Speed of the projectile (default: 10.0)
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._speed = speed
        self._active = False
    
    def move(self) -> Tuple[float, float]:
        """Move the projectile forward based on its direction and speed.
        
        Returns:
            Tuple[float, float]: New (x, y) position after movement
        """
        if not self._active:
            return (self._x, self._y)
        
        # Calculate new position based on direction and speed
        radians = math.radians(self._direction)
        self._x += math.sin(radians) * self._speed
        self._y += math.cos(radians) * self._speed
        
        return (self._x, self._y)
    
    def interact(self, other_object: object) -> bool:
        """Handle interaction with another object.
        
        Args:
            other_object: The object to interact with
            
        Returns:
            bool: True if interaction was successful, False otherwise
        """
        # For simplicity, assume interaction with any object results in projectile destruction
        # In a more complex game, this could check for specific types of objects
        if hasattr(other_object, 'position'):
            # Simple distance-based interaction check
            other_x, other_y = other_object.position
            distance = math.sqrt((self._x - other_x)**2 + (self._y - other_y)**2)
            
            # If close enough to trigger interaction
            if distance < 10.0:
                self._active = False
                return True
                
        return False
    
    def activate(self, x: float, y: float, direction: float) -> None:
        """Activate the projectile at a specific position and direction.
        
        Args:
            x: X coordinate to activate at
            y: Y coordinate to activate at
            direction: Direction to travel
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._active = True
    
    def deactivate(self) -> None:
        """Deactivate the projectile."""
        self._active = False
    
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: Current (x, y) position
        """
        return (self._x, self._y)
    
    @property
    def direction(self) -> float:
        """Get the current direction of the projectile.
        
        Returns:
            float: Current direction in degrees
        """
        return self._direction
    
    @property
    def speed(self) -> float:
        """Get the speed of the projectile.
        
        Returns:
            float: Projectile speed
        """
        return self._speed
    
    @property
    def active(self) -> bool:
        """Check if the projectile is currently active.
        
        Returns:
            bool: True if active, False otherwise
        """
        return self._active