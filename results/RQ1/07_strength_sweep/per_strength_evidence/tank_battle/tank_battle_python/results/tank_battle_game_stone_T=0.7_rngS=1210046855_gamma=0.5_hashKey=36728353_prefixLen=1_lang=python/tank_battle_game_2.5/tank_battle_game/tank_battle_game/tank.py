"""
Tank domain entity module for the tank battle game.

This module implements the tank movement and firing logic,
representing a tank in the game world.
"""

from typing import Optional


class Tank:
    """Represents a tank in the tank battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """Initialize a tank with position and direction.
        
        Args:
            x: The x-coordinate of the tank's position.
            y: The y-coordinate of the tank's position.
            direction: The direction the tank is facing in degrees.
        """
        self._x = x
        self._y = y
        self._direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """Move the tank forward in its current direction.
        
        Args:
            distance: The distance to move forward.
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # and possibly collision checking
        self._x += distance * 0.1
        self._y += distance * 0.1
    
    def fire(self) -> Optional[bool]:
        """Fire a projectile from the tank.
        
        Returns:
            True if the tank successfully fired a projectile, 
            None if no projectile can be fired (e.g., cooldown).
        """
        # In a simplified version, we just return True to indicate firing
        # A more complex implementation might include cooldowns or ammo counts
        return True