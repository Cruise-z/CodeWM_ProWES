"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple, Optional


class Tank:
    """
    Tank entity class representing a player's tank in the battle game.
    
    This class encapsulates the behavior of a tank including movement and firing capabilities.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """
        Initialize a tank with a given position and direction.
        
        Args:
            position: Tuple of (x, y) coordinates representing the tank's position
            direction: Angle in degrees indicating the tank's facing direction
        """
        self._position = position
        self._direction = direction
        self._speed = 5.0
        self._fire_cooldown = 0

    def move(self) -> None:
        """
        Move the tank based on its current direction and speed.
        
        Updates the tank's position according to its movement parameters.
        """
        # Simple movement logic - in a real implementation this would involve
        # more complex physics or game mechanics
        x, y = self._position
        # Convert direction to radians for calculation
        import math
        rad = math.radians(self._direction)
        new_x = x + self._speed * math.cos(rad)
        new_y = y + self._speed * math.sin(rad)
        self._position = (new_x, new_y)

    def fire(self) -> Optional[Tuple[float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Position tuple (x, y) of the fired projectile, or None if on cooldown.
        """
        if self._fire_cooldown <= 0:
            # Reset cooldown
            self._fire_cooldown = 10
            # Return position of the projectile (in front of tank)
            import math
            rad = math.radians(self._direction)
            x, y = self._position
            proj_x = x + 20 * math.cos(rad)
            proj_y = y + 20 * math.sin(rad)
            return (proj_x, proj_y)
        return None

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            Tuple of (x, y) coordinates representing the tank's position
        """
        return self._position

    def get_direction(self) -> float:
        """
        Get the current direction the tank is facing.
        
        Returns:
            Angle in degrees indicating the tank's facing direction
        """
        return self._direction

    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the tank's position.
        
        Args:
            position: Tuple of (x, y) coordinates to set as the tank's new position
        """
        self._position = position

    def set_direction(self, direction: float) -> None:
        """
        Set the tank's facing direction.
        
        Args:
            direction: Angle in degrees to set as the tank's new direction
        """
        self._direction = direction

    def update(self) -> None:
        """
        Update the tank's internal state.
        
        Decrements the fire cooldown timer.
        """
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1