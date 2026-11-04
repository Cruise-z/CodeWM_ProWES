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
            Tuple of (x, y, direction) if fired, None otherwise
        """
        # Simple cooldown mechanism
        if self._fire_cooldown <= 0:
            self._fire_cooldown = 10  # Cooldown frames
            # Return projectile parameters: position and direction
            return (*self._position, self._direction)
        return None

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            Current (x, y) coordinates
        """
        return self._position

    def get_direction(self) -> float:
        """
        Get the current direction of the tank.
        
        Returns:
            Current facing direction in degrees
        """
        return self._direction

    def set_direction(self, direction: float) -> None:
        """
        Set the tank's facing direction.
        
        Args:
            direction: New facing direction in degrees
        """
        self._direction = direction

    def update(self) -> None:
        """
        Update the tank's internal state.
        
        This method handles any necessary updates such as cooldown reduction.
        """
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1