"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

from typing import Optional
from tank_battle_game.collision import Collision


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
            speed: Speed of the projectile movement
        """
        self.x: float = x
        self.y: float = y
        self.direction: float = direction
        self.speed: float = speed
        self.active: bool = True
        
    def move(self, distance: Optional[float] = None) -> None:
        """
        Move the projectile forward in its current direction.
        
        Args:
            distance: Distance to move forward. If None, uses the projectile's speed.
        """
        if not self.active:
            return
            
        move_distance = distance if distance is not None else self.speed
            
        # Simple movement logic - in a real implementation this would involve
        # trigonometric calculations for direction
        self.x += move_distance * 0.1
        self.y += move_distance * 0.1
        
    def interact(self) -> None:
        """
        Handle projectile interactions such as hitting targets or boundaries.
        
        This method can be extended to include collision handling with other objects.
        """
        if not self.active:
            return
            
        # Simple boundary check - deactivate if projectile moves off screen
        # In a real implementation, this would be more sophisticated
        if self.x < 0 or self.x > 100 or self.y < 0 or self.y > 100:
            self.active = False