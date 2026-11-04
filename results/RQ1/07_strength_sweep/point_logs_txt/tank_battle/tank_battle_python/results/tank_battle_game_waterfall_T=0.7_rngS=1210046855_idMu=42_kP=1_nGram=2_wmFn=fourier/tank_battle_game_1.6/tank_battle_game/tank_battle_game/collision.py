"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game entities.
"""

from typing import Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self, threshold: float = 10.0) -> None:
        """
        Initialize the collision detector with a distance threshold.
        
        Args:
            threshold (float): The minimum distance between objects for a collision.
        """
        self.threshold = threshold
    
    def detect(self, tank: Tank, projectile: Optional[Projectile]) -> bool:
        """
        Detect if a collision occurs between the tank and projectile.
        
        Args:
            tank (Tank): The tank object to check collision with.
            projectile (Optional[Projectile]): The projectile object to check collision with.
            
        Returns:
            bool: True if collision occurs, False otherwise.
        """
        # If no projectile exists, no collision is possible
        if not projectile:
            return False
        
        # Calculate the distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance_squared = dx * dx + dy * dy
        
        # Check if distance is less than or equal to threshold
        return distance_squared <= self.threshold * self.threshold