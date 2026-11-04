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
        
    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its direction
        and a fixed movement speed.
        """
        # Simple movement logic - in a real implementation this would be more complex
        # For now we just increment the y position (moving forward)
        self.y += 1.0
        
    def can_fire(self) -> bool:
        """
        Check if the tank is allowed to fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise
        """
        return self._can_fire_flag
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Projectile: A new projectile object or None if tank cannot fire
        """
        if not self.can_fire():
            return None
            
        # Create a new projectile at the tank's position and direction
        projectile = Projectile(
            x=self.x,
            y=self.y,
            direction=self.direction
        )
        
        # Reset fire flag to prevent continuous firing
        self._can_fire_flag = False
        
        return projectile