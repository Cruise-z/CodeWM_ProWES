"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple, Optional


class Tank:
    """
    Tank entity class representing a player's tank in the game.
    
    This class encapsulates the tank's position, direction, and behavior
    such as movement and firing projectiles.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: Initial (x, y) coordinates of the tank
            direction: Initial direction in degrees (0 = right)
        """
        self._position = position
        self._direction = direction
        self._speed = 5.0
        self._fire_cooldown = 0

    def move(self) -> None:
        """
        Move the tank based on its current direction and speed.
        
        This method updates the tank's position according to its direction
        and movement speed.
        """
        x, y = self._position
        # Convert direction to radians for calculation
        import math
        rad = math.radians(self._direction)
        # Calculate new position
        new_x = x + self._speed * math.cos(rad)
        new_y = y + self._speed * math.sin(rad)
        self._position = (new_x, new_y)

    def fire(self) -> Optional[Tuple[float, float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            A tuple containing (x, y, direction) of the fired projectile,
            or None if the tank is on cooldown.
        """
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1
            return None
            
        # Reset cooldown
        self._fire_cooldown = 10
        
        # Return projectile parameters (position and direction)
        return (*self._position, self._direction)