"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up initial tank properties including position, direction, and fire status.
        """
        self._x: float = 0.0
        self._y: float = 0.0
        self._direction: float = 0.0
        self._can_fire_flag: bool = True
        
    def move(self) -> None:
        """
        Move the tank in its current direction.
        
        Updates the tank's position based on its current direction and speed.
        In a real implementation, this would include more complex movement logic.
        """
        # Simple movement logic - moves forward in current direction
        # In a full implementation, this might involve speed, acceleration, etc.
        self._x += 1.0 * self._direction
        self._y += 1.0 * self._direction
        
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
        
        Creates and returns a new projectile object in front of the tank.
        Sets the fire flag to False to prevent multiple immediate firings.
        
        Returns:
            Optional[Projectile]: A new projectile object or None if cannot fire.
        """
        if not self.can_fire():
            return None
            
        # Create a new projectile at the tank's position
        projectile = Projectile(self._x, self._y, self._direction)
        
        # Reset fire capability temporarily
        self._can_fire_flag = False
        
        return projectile