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
        self._can_fire_flag: bool = True
        
    def move(self, distance: float = 1.0) -> None:
        """
        Move the tank forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # Simple movement logic - in a real implementation this would involve
        # trigonometric calculations for direction
        self.x += distance * 0.1
        self.y += distance * 0.1
        
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            True if the tank can fire, False otherwise
        """
        return self._can_fire_flag
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            A new Projectile object if successful, None otherwise
        """
        if not self.can_fire():
            return None
            
        # Create a projectile at the tank's position and direction
        projectile = Projectile(
            x=self.x,
            y=self.y,
            direction=self.direction
        )
        
        # Reset fire flag to prevent continuous firing
        self._can_fire_flag = False
        
        return projectile
        
    def reset_fire_capability(self) -> None:
        """
        Reset the tank's ability to fire.
        """
        self._can_fire_flag = True