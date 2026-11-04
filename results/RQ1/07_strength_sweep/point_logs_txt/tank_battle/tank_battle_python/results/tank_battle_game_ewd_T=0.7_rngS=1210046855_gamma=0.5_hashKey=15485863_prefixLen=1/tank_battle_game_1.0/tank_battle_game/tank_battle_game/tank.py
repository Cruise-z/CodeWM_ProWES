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
        self._x: float = x
        self._y: float = y
        self._direction: float = direction
        self._can_fire_flag: bool = True
    
    def move(self) -> None:
        """
        Move the tank forward.
        
        This method updates the tank's position based on its current direction.
        """
        # Simple movement logic - in a real game this would be more complex
        # For now, we'll just increment the y position
        self._y += 1
    
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise
        """
        return self._can_fire_flag
    
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Projectile: A new projectile object or None if cannot fire
        """
        if not self.can_fire():
            return None
        
        # Create a new projectile at the tank's position and direction
        projectile = Projectile(
            x=self._x,
            y=self._y,
            direction=self._direction
        )
        
        # Reset fire flag to prevent continuous firing
        self._can_fire_flag = False
        
        return projectile
    
    def reset_fire(self) -> None:
        """
        Reset the tank's ability to fire.
        
        This allows the tank to fire again after a cooldown period.
        """
        self._can_fire_flag = True