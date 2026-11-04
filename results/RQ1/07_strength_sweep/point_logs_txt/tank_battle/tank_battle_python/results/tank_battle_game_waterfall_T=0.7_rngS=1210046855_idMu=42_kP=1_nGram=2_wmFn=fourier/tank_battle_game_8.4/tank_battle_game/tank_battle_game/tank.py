"""
Tank entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank entity in the battle game."""
    
    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self.x: float = 0.0
        self.y: float = 0.0
        self.direction: float = 0.0
        self.can_fire_flag: bool = True
        
    def move(self) -> None:
        """
        Move the tank based on its current direction.
        
        This method updates the tank's position based on its movement logic.
        """
        # Simple movement logic - moves forward in current direction
        self.x += 1.0 * self.direction
        
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self.can_fire_flag
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile object if fired, None otherwise.
        """
        if self.can_fire():
            # Reset fire flag to prevent consecutive firing
            self.can_fire_flag = False
            # Create and return a new projectile
            return Projectile(self.x, self.y, self.direction)
        return None