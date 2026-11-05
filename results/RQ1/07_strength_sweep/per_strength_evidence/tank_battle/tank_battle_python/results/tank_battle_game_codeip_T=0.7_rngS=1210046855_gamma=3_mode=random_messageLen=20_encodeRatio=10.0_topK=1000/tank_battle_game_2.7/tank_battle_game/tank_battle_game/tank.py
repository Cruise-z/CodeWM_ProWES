"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x: The x-coordinate of the tank's position (default: 0.0)
            y: The y-coordinate of the tank's position (default: 0.0)
            direction: The direction the tank is facing in degrees (default: 0.0)
        """
        self._x = x
        self._y = y
        self._direction = direction
    
    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its direction
        and a predefined movement speed.
        """
        # In a real implementation, this would update the tank's position
        # based on its direction and speed
        pass
    
    def fire(self) -> Optional[bool]:
        """
        Fire a projectile from the tank.
        
        Returns:
            bool: True if the tank successfully fired a projectile, 
                  None if no projectile was fired (e.g., out of ammo).
        """
        # In a real implementation, this would create and launch a projectile
        # and potentially handle ammunition or cooldowns
        return True