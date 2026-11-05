"""
Projectile domain entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, active: bool = False) -> None:
        """Initialize a projectile with position, direction, and activation status.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is traveling in degrees
            active: Whether the projectile is currently in flight
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._active = active
    
    def move(self, distance: float = 1.0) -> None:
        """Move the projectile forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # Simple movement implementation - in a real game this would involve 
        # trigonometry to calculate new position based on direction
        if self._active:
            self._y += distance
    
    def interact(self) -> None:
        """Handle interactions when the projectile is active.
        
        This method could handle things like explosions, damage calculation, etc.
        """
        # In a more complex implementation, this might check for collisions
        # or trigger effects when the projectile interacts with the environment
        pass
    
    def set_position(self, x: float, y: float) -> None:
        """Set the projectile's position.
        
        Args:
            x: New X coordinate
            y: New Y coordinate
        """
        self._x = x
        self._y = y
    
    def set_direction(self, direction: float) -> None:
        """Set the projectile's direction.
        
        Args:
            direction: New direction in degrees
        """
        self._direction = direction
    
    def set_active(self, active: bool) -> None:
        """Set whether the projectile is active (in flight).
        
        Args:
            active: True if the projectile should be active, False otherwise
        """
        self._active = active
    
    def is_active(self) -> bool:
        """Check if the projectile is currently active.
        
        Returns:
            True if the projectile is active, False otherwise
        """
        return self._active
    
    def get_position(self) -> tuple[float, float]:
        """Get the projectile's current position.
        
        Returns:
            A tuple containing (x, y) coordinates
        """
        return (self._x, self._y)
    
    def get_direction(self) -> float:
        """Get the projectile's current direction.
        
        Returns:
            The direction in degrees
        """
        return self._direction