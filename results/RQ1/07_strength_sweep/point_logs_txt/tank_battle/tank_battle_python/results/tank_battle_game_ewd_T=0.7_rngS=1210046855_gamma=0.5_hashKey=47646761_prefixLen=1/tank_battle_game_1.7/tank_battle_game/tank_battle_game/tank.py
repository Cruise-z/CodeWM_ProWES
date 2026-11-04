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
        
    def move(self, forward: bool = True, turn_left: bool = False, 
             turn_right: bool = False) -> None:
        """
        Move the tank based on input commands.
        
        Args:
            forward: Whether to move forward
            turn_left: Whether to turn left
            turn_right: Whether to turn right
        """
        # Update direction based on turning commands
        if turn_left:
            self._direction -= 10.0  # Turn 10 degrees left
        if turn_right:
            self._direction += 10.0  # Turn 10 degrees right
            
        # Normalize direction to [0, 360) range
        self._direction %= 360.0
        
        # Calculate movement vector
        import math
        rad = math.radians(self._direction)
        dx = math.cos(rad) * self._speed if forward else 0.0
        dy = math.sin(rad) * self._speed if forward else 0.0
        
        # Update position
        x, y = self._position
        self._position = (x + dx, y + dy)
        
    def fire(self) -> Optional[Tuple[float, float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Projectile parameters (x, y, direction) if fired, None otherwise
        """
        # Check cooldown
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1
            return None
            
        # Reset cooldown
        self._fire_cooldown = 10  # 10 ticks cooldown
        
        # Return projectile parameters (position and direction)
        return self._position + (self._direction,)
        
    @property
    def position(self) -> Tuple[float, float]:
        """Get current tank position."""
        return self._position
        
    @property
    def direction(self) -> float:
        """Get current tank direction."""
        return self._direction