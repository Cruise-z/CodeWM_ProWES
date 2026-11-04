"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, health: int = 100) -> None:
        """
        Initialize a tank with position and health.
        
        Args:
            x (float): Initial x-coordinate of the tank.
            y (float): Initial y-coordinate of the tank.
            health (int): Initial health points of the tank.
        """
        self.x = x
        self.y = y
        self.health = health
        self._can_fire_flag = True
    
    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the tank by given deltas.
        
        Args:
            dx (float): Change in x-coordinate.
            dy (float): Change in y-coordinate.
        """
        self.x += dx
        self.y += dy
    
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self._can_fire_flag
    
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile instance if firing is successful,
                                  None otherwise.
        """
        if self.can_fire():
            # Reset fire flag to prevent continuous firing
            self._can_fire_flag = False
            # Create and return a new projectile at the tank's position
            return Projectile(self.x, self.y)
        return None
    
    def reset_firing(self) -> None:
        """
        Reset the tank's firing capability.
        """
        self._can_fire_flag = True