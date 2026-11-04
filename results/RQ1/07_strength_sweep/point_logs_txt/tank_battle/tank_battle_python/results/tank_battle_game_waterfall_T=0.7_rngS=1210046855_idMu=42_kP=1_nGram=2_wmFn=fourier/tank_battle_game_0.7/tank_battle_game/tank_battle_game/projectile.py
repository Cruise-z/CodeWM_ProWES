"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize the projectile with a position, direction, and speed.
        
        Args:
            position: The (x, y) coordinates of the projectile's position.
            direction: The direction the projectile is traveling in degrees.
            speed: The speed at which the projectile moves.
        """
        self._position = position
        self._direction = direction
        self._speed = speed

    def move(self) -> None:
        """
        Move the projectile forward in its current direction.
        
        This method updates the projectile's position based on its direction and speed.
        """
        # In a more complete implementation, this would update the projectile's position
        # based on its direction, speed, and time delta
        pass

    def interact(self) -> None:
        """
        Interact with the game environment.
        
        This method would typically handle interactions such as hitting targets,
        terrain, or other game objects.
        """
        # In a more complete implementation, this would check for interactions
        # with other game objects and respond accordingly
        pass

    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The (x, y) coordinates of the projectile's position.
        """
        return self._position

    @property
    def direction(self) -> float:
        """
        Get the current direction of the projectile.
        
        Returns:
            The direction the projectile is traveling in degrees.
        """
        return self._direction

    @property
    def speed(self) -> float:
        """
        Get the current speed of the projectile.
        
        Returns:
            The speed at which the projectile moves.
        """
        return self._speed