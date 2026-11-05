"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction
capabilities.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class handles projectile movement, position tracking, and interaction
    with game objects.
    """

    def __init__(self, x: float = 0.0, y: float = 0.0, speed: float = 5.0) -> None:
        """
        Initialize the projectile with starting position and speed.
        
        Args:
            x: Initial X coordinate of the projectile
            y: Initial Y coordinate of the projectile
            speed: Movement speed of the projectile
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = speed
        self._active: bool = True

    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the projectile by the specified delta values.
        
        Args:
            dx: Change in X coordinate
            dy: Change in Y coordinate
        """
        self._x += dx
        self._y += dy

    def interact(self, target: Optional[Tank] = None) -> None:
        """
        Handle interaction with a target object.
        
        Args:
            target: Optional tank that the projectile interacts with
        """
        # If projectile hits a tank, damage the tank
        if target is not None:
            target.take_damage(25)  # Deal fixed damage
        
        # Mark projectile as inactive after interaction
        self._active = False

    def is_active(self) -> bool:
        """
        Check if the projectile is still active.
        
        Returns:
            True if projectile is active, False otherwise
        """
        return self._active

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            Tuple containing (x, y) coordinates
        """
        return (self._x, self._y)

    def get_speed(self) -> float:
        """
        Get the speed of the projectile.
        
        Returns:
            Current speed value
        """
        return self._speed