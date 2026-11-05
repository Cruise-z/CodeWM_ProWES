"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction with game elements.
"""

from typing import Optional
from tank_battle_game.collision import Collision


class Projectile:
    """Represents a projectile fired from a tank."""

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is traveling in degrees
            speed: Speed of the projectile
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = speed
        self.active = True

    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        Updates the projectile's position according to its movement parameters.
        """
        # Simple movement logic - moving forward in current direction
        self.x += self.speed * 0.1  # Example movement calculation
        self.y += self.speed * 0.1

    def interact(self) -> None:
        """
        Handle interaction of the projectile with game environment.
        
        This could include hitting boundaries, obstacles, or other entities.
        For now, we'll just mark it as inactive when it moves too far.
        """
        # Example interaction - deactivate if projectile moves too far
        if abs(self.x) > 1000 or abs(self.y) > 1000:
            self.active = False

    def get_collision_info(self) -> tuple[float, float, float]:
        """
        Get the projectile's current position and direction for collision detection.
        
        Returns:
            tuple: A tuple containing (x, y, direction) of the projectile
        """
        return (self.x, self.y, self.direction)