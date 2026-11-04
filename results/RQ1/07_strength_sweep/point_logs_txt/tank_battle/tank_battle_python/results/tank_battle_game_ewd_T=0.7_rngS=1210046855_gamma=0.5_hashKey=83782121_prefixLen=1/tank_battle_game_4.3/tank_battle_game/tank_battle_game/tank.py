"""
Tank domain entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behavior.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """Initialize a tank with position and direction.
        
        Args:
            x: X coordinate of the tank's position
            y: Y coordinate of the tank's position
            direction: Direction the tank is facing in degrees
        """
        self._x = x
        self._y = y
        self._direction = direction
    
    def move(self, distance: float = 1.0) -> None:
        """Move the tank forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # Simple movement implementation - in a real game this would involve 
        # trigonometry to calculate new position based on direction
        self._y += distance
    
    def fire(self, projectile: Projectile) -> None:
        """Fire a projectile from the tank.
        
        Args:
            projectile: The projectile to be fired
        """
        # Initialize the projectile with the tank's current position and direction
        projectile.set_position(self._x, self._y)
        projectile.set_direction(self._direction)
        projectile.set_active(True)