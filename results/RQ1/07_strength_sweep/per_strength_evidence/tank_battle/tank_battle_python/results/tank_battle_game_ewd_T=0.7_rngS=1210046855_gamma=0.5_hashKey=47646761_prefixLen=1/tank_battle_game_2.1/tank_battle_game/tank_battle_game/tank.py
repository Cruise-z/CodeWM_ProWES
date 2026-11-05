"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing behaviors.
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
            direction: Initial facing direction in degrees (0 = right)
        """
        self._position = position
        self._direction = direction
        self._speed = 5.0  # Units per tick
        self._fire_cooldown = 0  # Cooldown period between shots
        
    def move(self, forward: bool = True) -> None:
        """
        Move the tank forward or backward.
        
        Args:
            forward: True to move forward, False to move backward
        """
        # Calculate movement vector based on direction
        import math
        radians = math.radians(self._direction)
        dx = math.cos(radians) * self._speed * (1 if forward else -1)
        dy = math.sin(radians) * self._speed * (1 if forward else -1)
        
        # Update position
        x, y = self._position
        self._position = (x + dx, y + dy)
        
    def turn(self, angle: float) -> None:
        """
        Turn the tank by a specified angle.
        
        Args:
            angle: Angle to turn in degrees (positive = clockwise)
        """
        self._direction = (self._direction + angle) % 360
        
    def fire(self) -> Optional[Tuple[float, float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            A tuple containing (x, y, direction) of the fired projectile,
            or None if the tank is on cooldown.
        """
        if self._fire_cooldown > 0:
            return None
            
        # Set cooldown period
        self._fire_cooldown = 10  # Frames until next shot allowed
        
        # Return projectile parameters (position and direction)
        return (*self._position, self._direction)
        
    def update(self) -> None:
        """
        Update the tank's internal state.
        
        This method should be called each frame to handle cooldowns and other updates.
        """
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1