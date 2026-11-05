"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behavior.
"""

from typing import Optional, Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up initial projectile properties including position, direction, and active status.
        """
        self._x: float = 0.0
        self._y: float = 0.0
        self._direction: float = 0.0
        self._active: bool = False

    def move(self) -> None:
        """
        Move the projectile forward based on its current direction.
        
        Updates the projectile's position according to its current direction and speed.
        """
        # Simple movement logic - in a real game this would be more complex
        # For now we just increment the x position based on direction
        self._x += 2.0 * self._direction

    def interact(self, collision_result: Optional[bool]) -> None:
        """
        Handle interaction with other game objects (e.g., collisions).
        
        Args:
            collision_result: Result of collision detection. 
                             None means no collision detected.
                             True means collision occurred.
        """
        # If collision occurred, deactivate the projectile
        if collision_result:
            self._active = False

    def set_position(self, x: float, y: float) -> None:
        """
        Set the projectile's initial position.
        
        Args:
            x: X coordinate of the projectile.
            y: Y coordinate of the projectile.
        """
        self._x = x
        self._y = y

    def set_direction(self, direction: float) -> None:
        """
        Set the projectile's direction.
        
        Args:
            direction: Direction angle of the projectile.
        """
        self._direction = direction

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple containing (x, y) coordinates of the projectile.
        """
        return (self._x, self._y)

    def is_active(self) -> bool:
        """
        Check if the projectile is currently active.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._active