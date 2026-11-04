"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple, Optional


class Tank:
    """
    Tank entity class representing a player-controlled vehicle in the game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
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
        
        This method updates the tank's position according to its movement parameters.
        """
        # Simple movement logic - in a real implementation this would be more complex
        x, y = self._position
        # Convert direction to radians for calculation
        import math
        rad = math.radians(self._direction)
        new_x = x + self._speed * math.cos(rad)
        new_y = y + self._speed * math.sin(rad)
        self._position = (new_x, new_y)
        
    def fire(self) -> Optional[Tuple[float, float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            A tuple containing projectile position and direction if fired, None otherwise.
        """
        # Simple cooldown mechanism
        if self._fire_cooldown <= 0:
            self._fire_cooldown = 10  # Cooldown period
            # Return projectile parameters (position, direction)
            return (*self._position, self._direction)
        return None
        
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            Current (x, y) coordinates of the tank
        """
        return self._position
        
    def get_direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            Current facing direction in degrees
        """
        return self._direction
        
    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the position of the tank.
        
        Args:
            position: New (x, y) coordinates for the tank
        """
        self._position = position
        
    def set_direction(self, direction: float) -> None:
        """
        Set the direction of the tank.
        
        Args:
            direction: New facing direction in degrees
        """
        self._direction = direction