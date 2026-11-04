"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction behaviors.
"""

from typing import Tuple, Optional
import math


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0, speed: float = 10.0) -> None:
        """Initialize the projectile with a position, direction, and speed.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            direction: The initial direction of the projectile in degrees.
            speed: The speed of the projectile in units per second.
        """
        self._position = position
        self._direction = direction
        self._speed = speed
        self._active = False
    
    def move(self, delta_time: float = 1.0) -> None:
        """Move the projectile based on its direction and speed.
        
        Args:
            delta_time: Time elapsed since last move in seconds.
        """
        if not self._active:
            return
            
        # Calculate displacement based on direction and speed
        rad = math.radians(self._direction)
        dx = self._speed * math.sin(rad) * delta_time
        dy = self._speed * math.cos(rad) * delta_time
        
        # Update position
        x, y = self._position
        self._position = (x + dx, y + dy)
        
        print(f"Projectile moved to position: {self._position}")
    
    def interact(self) -> None:
        """Handle interactions of the projectile (e.g., collision detection)."""
        # In a more complex implementation, this could trigger collision detection
        # or other game mechanics when the projectile interacts with objects
        if self._active:
            print("Projectile interacting with environment")
    
    def fire(self, position: Tuple[float, float], direction: float) -> None:
        """Activate the projectile at a specific position and direction.
        
        Args:
            position: The position from where the projectile is fired.
            direction: The direction the projectile should travel.
        """
        self._position = position
        self._direction = direction
        self._active = True
        print(f"Projectile fired from position: {position}, direction: {direction} degrees")
    
    def deactivate(self) -> None:
        """Deactivate the projectile (e.g., when it hits something or goes out of bounds)."""
        self._active = False
        print("Projectile deactivated")
    
    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            The current (x, y) position.
        """
        return self._position
    
    def is_active(self) -> bool:
        """Check if the projectile is currently active.
        
        Returns:
            True if the projectile is active, False otherwise.
        """
        return self._active