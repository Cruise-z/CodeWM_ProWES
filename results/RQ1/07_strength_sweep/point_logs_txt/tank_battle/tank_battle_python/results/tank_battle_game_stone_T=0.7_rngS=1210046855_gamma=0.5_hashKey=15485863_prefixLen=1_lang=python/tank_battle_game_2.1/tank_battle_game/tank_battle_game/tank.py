"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game."""
    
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
        self.can_fire_flag: bool = True
        
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward or backward.
        
        Args:
            distance: Distance to move (positive = forward, negative = backward)
        """
        # Simple movement logic - in a real game this would involve trigonometry
        # to calculate new position based on direction
        self.x += distance * 0.1
        self.y += distance * 0.1
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            A new Projectile instance if firing is successful, None otherwise
        """
        if self.can_fire_flag:
            # Create a new projectile at the tank's position and direction
            projectile = Projectile(
                x=self.x,
                y=self.y,
                direction=self.direction
            )
            # Reset fire flag to prevent continuous firing
            self.can_fire_flag = False
            return projectile
        return None
        
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            True if the tank can fire, False otherwise
        """
        return self.can_fire_flag