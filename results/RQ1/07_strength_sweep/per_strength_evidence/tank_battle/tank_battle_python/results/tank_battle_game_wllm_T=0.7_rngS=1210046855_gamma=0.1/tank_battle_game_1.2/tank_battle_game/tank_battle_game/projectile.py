"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple
from tank_battle_game.tank import Tank


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class handles projectile movement and interaction with other game entities.
    """

    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with starting position.
        
        Args:
            x: The initial x-coordinate of the projectile.
            y: The initial y-coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = 5.0
        self._damage: int = 25

    def move(self) -> None:
        """
        Move the projectile forward based on its speed.
        
        This method updates the projectile's position in the game world.
        """
        # In a real implementation, this would move the projectile in a direction
        # For this implementation, we'll move it upward (positive y direction)
        self._y += self._speed

    def interact(self, tank: Tank) -> None:
        """
        Handle interaction between projectile and tank.
        
        Args:
            tank: The tank that the projectile interacts with.
        """
        # Apply damage to the tank
        tank.take_damage(self._damage)

    def is_out_of_bounds(self) -> bool:
        """
        Check if the projectile is out of game bounds.
        
        Returns:
            bool: True if the projectile is out of bounds, False otherwise.
        """
        # Simple boundary check - consider out of bounds if y > 1000
        return self._y > 1000.0

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: The (x, y) position of the projectile.
        """
        return (self._x, self._y)

    def get_damage(self) -> int:
        """
        Get the damage value of the projectile.
        
        Returns:
            int: The damage points of the projectile.
        """
        return self._damage