"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Tuple, Optional


class Tank:
    """
    Tank entity class representing a player-controlled vehicle in the game.
    
    This class encapsulates the behavior of a tank including movement and firing.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 direction: float = 0.0) -> None:
        """
        Initialize the tank with a position and direction.
        
        Args:
            position: Initial (x, y) coordinates of the tank
            direction: Initial facing direction in degrees
        """
        self._position = position
        self._direction = direction
        self._speed = 5.0
        self._fire_cooldown = 0

    def move(self) -> None:
        """
        Move the tank based on its current direction and speed.
        
        This method updates the tank's position according to its movement physics.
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
            Tuple of (x, y, direction) if projectile is fired, None otherwise.
            Returns None if the tank is on cooldown.
        """
        if self._fire_cooldown > 0:
            return None
            
        # Set cooldown period
        self._fire_cooldown = 10
        
        # Return projectile parameters (position and direction)
        return (*self._position, self._direction)

    def update(self) -> None:
        """
        Update the tank's internal state.
        
        This method handles cooldown updates and other time-based behaviors.
        """
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1