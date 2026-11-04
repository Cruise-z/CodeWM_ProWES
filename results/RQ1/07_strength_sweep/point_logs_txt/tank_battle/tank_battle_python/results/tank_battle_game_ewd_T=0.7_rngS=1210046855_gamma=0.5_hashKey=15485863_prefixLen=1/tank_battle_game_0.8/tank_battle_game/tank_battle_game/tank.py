"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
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
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        self._can_fire_flag: bool = True
    
    def move(self) -> None:
        """
        Move the tank forward.
        
        This method updates the tank's position based on its current direction.
        """
        # Simple movement logic - moves 1 unit forward in current direction
        # In a real implementation, this would involve more complex physics
        self._x += 1 * cos(radians(self._direction))
        self._y += 1 * sin(radians(self._direction))
    
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Projectile: A new projectile object if firing is successful, None otherwise.
        """
        if self._can_fire_flag:
            # Create a new projectile at the tank's position and direction
            projectile = Projectile(
                x=self._x,
                y=self._y,
                direction=self._direction
            )
            
            # Reset fire capability until cooldown expires
            self._can_fire_flag = False
            
            return projectile
        
        return None
    
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self._can_fire_flag
    
    def reset_fire_cooldown(self) -> None:
        """
        Reset the tank's fire cooldown.
        
        This allows the tank to fire again after a cooldown period.
        """
        self._can_fire_flag = True


# Helper functions for movement calculations
from math import cos, sin, radians