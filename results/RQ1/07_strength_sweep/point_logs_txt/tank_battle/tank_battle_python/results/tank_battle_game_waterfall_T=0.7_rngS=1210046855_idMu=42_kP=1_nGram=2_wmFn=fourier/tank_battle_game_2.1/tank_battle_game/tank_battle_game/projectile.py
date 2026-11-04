"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction with game elements.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank."""

    def __init__(self, x: float, y: float, direction: float, speed: float = 10.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X coordinate of the projectile's starting position
            y: Y coordinate of the projectile's starting position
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
        # Move the projectile in its current direction
        self.x += self.speed * 0.1
        self.y += self.speed * 0.1

    def interact(self) -> None:
        """
        Handle interactions with the game environment.
        
        This method currently checks if the projectile has moved off-screen
        and marks it as inactive if so. In a more complex implementation,
        this could handle boundary collisions or other environmental interactions.
        """
        # Example interaction: mark projectile as inactive if it moves too far
        # In a real implementation, this might check screen boundaries or obstacles
        if self.x > 1000 or self.y > 1000 or self.x < 0 or self.y < 0:
            self.active = False

    def hit_tank(self, tank: Tank) -> bool:
        """
        Check if the projectile has hit a tank.
        
        Args:
            tank: The tank to check for collision with
            
        Returns:
            bool: True if the projectile hits the tank, False otherwise
        """
        # Simple distance-based collision detection
        dx = self.x - tank.x
        dy = self.y - tank.y
        distance_squared = dx * dx + dy * dy
        
        # Assume tank has a radius of 20 units for collision purposes
        tank_radius = 20.0
        return distance_squared <= tank_radius * tank_radius