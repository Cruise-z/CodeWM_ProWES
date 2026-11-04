"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile movement logic and interaction handling,
representing projectiles in the game world.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the tank battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """Initialize a projectile with position and direction.
        
        Args:
            x: The x-coordinate of the projectile's position.
            y: The y-coordinate of the projectile's position.
            direction: The direction the projectile is moving in degrees.
        """
        self._x = x
        self._y = y
        self._direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """Move the projectile forward in its current direction.
        
        Args:
            distance: The distance to move forward.
        """
        # Simple movement logic - in a real game this would involve trigonometry
        self._x += distance * 0.2
        self._y += distance * 0.2
    
    def interact(self) -> Optional[bool]:
        """Handle interactions when the projectile is fired or hits something.
        
        Returns:
            True if the projectile interacts successfully (e.g., hits target),
            None if no interaction occurs.
        """
        # In a simplified version, we just return True to indicate interaction
        # A more complex implementation might check for collisions with tanks or obstacles
        return True