"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple
from tank_battle_game.collision import Collision


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class handles projectile movement and interaction with game objects.
    """

    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with a starting position.
        
        Args:
            x (float): Initial x-coordinate of the projectile.
            y (float): Initial y-coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = 5.0  # pixels per frame
        self._is_active: bool = True

    def move(self) -> None:
        """
        Move the projectile forward based on its speed.
        
        This method updates the projectile's position.
        """
        # In a real implementation, this would update position based on direction
        # For now, we'll just move it forward along the x-axis
        self._x += self._speed

    def interact(self, collision_detector: Collision) -> None:
        """
        Handle interactions with other game objects.
        
        Args:
            collision_detector (Collision): The collision detection system.
        """
        # In a real implementation, this would check for collisions with tanks, walls, etc.
        # For now, we'll just mark the projectile as inactive
        self._is_active = False

    def is_out_of_bounds(self) -> bool:
        """
        Check if the projectile is outside the game boundaries.
        
        Returns:
            bool: True if the projectile is out of bounds, False otherwise.
        """
        # Simple boundary check - in a real game, this would depend on screen size
        return self._x > 1000 or self._x < 0 or self._y > 700 or self._y < 0

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the projectile.
        """
        return (self._x, self._y)

    def is_active(self) -> bool:
        """
        Check if the projectile is still active in the game.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._is_active