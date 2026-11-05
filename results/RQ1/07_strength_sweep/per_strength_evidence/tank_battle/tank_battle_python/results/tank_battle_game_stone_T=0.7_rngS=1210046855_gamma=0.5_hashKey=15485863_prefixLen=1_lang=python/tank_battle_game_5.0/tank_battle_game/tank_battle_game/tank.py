"""
Tank domain entity module for the tank battle game.

This module implements the Tank class with movement and firing capabilities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x: X coordinate of the tank's position
            y: Y coordinate of the tank's position
            direction: Direction the tank is facing in degrees
        """
        self.x: float = x
        self.y: float = y
        self.direction: float = direction
        
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # Simple movement implementation - in a real game this would involve
        # trigonometric calculations based on direction
        self.x += distance * 0.1  # Example movement logic
        self.y += distance * 0.1  # Example movement logic
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            A new Projectile object if fired, otherwise None
        """
        # Create and return a new projectile at the tank's position
        # The projectile should be created with the tank's current position and direction
        return Projectile(self.x, self.y, self.direction)