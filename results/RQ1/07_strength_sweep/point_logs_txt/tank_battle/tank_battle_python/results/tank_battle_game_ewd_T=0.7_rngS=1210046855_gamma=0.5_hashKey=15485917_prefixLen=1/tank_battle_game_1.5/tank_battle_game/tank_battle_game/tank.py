"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behavior.
"""

from typing import Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up initial tank properties including position, direction, and firing status.
        """
        self._x: float = 0.0
        self._y: float = 0.0
        self._direction: float = 0.0
        self._can_fire_flag: bool = True

    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        Updates the tank's position according to its current direction and speed.
        """
        # Simple movement logic - in a real game this would be more complex
        # For now we just increment the x position
        self._x += 1.0

    def can_fire(self) -> bool:
        """
        Check if the tank is allowed to fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self._can_fire_flag

    def fire(self, projectile: 'Projectile') -> None:
        """
        Fire a projectile from the tank.
        
        Args:
            projectile: The projectile object to be fired.
        """
        # Reset firing flag to prevent continuous firing
        self._can_fire_flag = False
        
        # In a real implementation, this would set the projectile's initial position
        # and velocity based on the tank's position and direction
        projectile.set_position(self._x, self._y)
        projectile.set_direction(self._direction)