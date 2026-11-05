"""Projectile entity module for the tank battle game."""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self) -> None:
        """Initialize the projectile with default position and state."""
        self._x: float = 0.0
        self._y: float = 0.0
        self._angle: float = 0.0
        self._is_active: bool = False
    
    def move(self) -> None:
        """Move the projectile forward."""
        # Simple movement logic - in a real implementation this would update position
        # based on angle and speed
        self._x += 2.0
        self._y += 2.0
    
    def interact(self) -> Optional[bool]:
        """Interact with targets or environment.
        
        Returns:
            Optional[bool]: True if interaction was successful, None otherwise.
        """
        # In a more complex implementation, this might handle collisions
        # or other interactions with game elements
        if self._is_active:
            self._is_active = False
            return True
        return None