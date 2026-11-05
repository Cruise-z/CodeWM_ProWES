"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Represents a tank in the battle game.
    
    This class encapsulates the behavior of a tank including movement
    and firing capabilities.
    """
    
    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self.x: float = 0.0
        self.y: float = 0.0
        self.direction: float = 0.0
        self.is_firing: bool = False
        self.can_fire_flag: bool = True
    
    def move(self) -> None:
        """
        Move the tank based on its current direction.
        
        Updates the tank's position according to its movement logic.
        """
        # Simple movement logic - moves forward in current direction
        self.x += 1.0 * self.direction
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile object if fired, None otherwise.
        """
        if self.can_fire_flag:
            self.is_firing = True
            self.can_fire_flag = False
            # Create and return a new projectile at the tank's position
            return Projectile(self.x, self.y)
        return None
    
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self.can_fire_flag
    
    def reset_fire_cooldown(self) -> None:
        """
        Reset the tank's firing cooldown.
        
        Allows the tank to fire again after a short cooldown period.
        """
        self.can_fire_flag = True
        self.is_firing = False