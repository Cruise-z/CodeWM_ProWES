"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile movement logic and interaction handling,
representing projectiles fired by tanks in the game world.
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
        self._active = False
    
    def move(self, distance: float = 1.0) -> None:
        """Move the projectile forward in its current direction.
        
        Args:
            distance: The distance to move forward.
        """
        # Simple movement logic - in a real game this would involve trigonometry
        self._x += distance * 0.1 * self._direction
        self._y += distance * 0.1 * self._direction
        
        # Mark as inactive after moving a certain distance
        if abs(self._x) > 100 or abs(self._y) > 100:
            self._active = False
    
    def interact(self) -> Optional[bool]:
        """Handle interactions when the projectile is fired.
        
        Returns:
            True if the projectile interacts successfully,
            None if the projectile is not active or cannot interact.
        """
        # In a more complex implementation, this might check for
        # collisions with other objects, damage application, etc.
        if not self._active:
            return None
            
        return True
    
    def activate(self) -> None:
        """Activate the projectile for movement and interaction."""
        self._active = True
    
    def deactivate(self) -> None:
        """Deactivate the projectile."""
        self._active = False
    
    def is_active(self) -> bool:
        """Check if the projectile is currently active.
        
        Returns:
            True if the projectile is active, False otherwise.
        """
        return self._active