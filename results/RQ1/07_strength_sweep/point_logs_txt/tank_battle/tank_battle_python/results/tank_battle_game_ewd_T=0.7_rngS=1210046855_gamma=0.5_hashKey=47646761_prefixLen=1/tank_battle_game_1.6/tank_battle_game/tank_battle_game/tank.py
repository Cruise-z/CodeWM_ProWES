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
        # Handle turning
        if turn_left:
            self._direction -= 5.0
        if turn_right:
            self._direction += 5.0
            
        # Normalize direction to [0, 360)
        self._direction %= 360.0
            
        # Handle movement
        if forward:
            # Calculate movement vector based on direction
            import math
            rad = math.radians(self._direction)
            dx = math.cos(rad) * self._speed
            dy = math.sin(rad) * self._speed
            self._position = (
                self._position[0] + dx,
                self._position[1] + dy
            )
            
    def fire(self) -> Optional[Tuple[float, float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            A tuple containing (x, y, direction) of the fired projectile,
            or None if the tank is on cooldown.
        """
        if self._fire_cooldown > 0:
            return None
            
        # Reset cooldown
        self._fire_cooldown = 10  # Frames until next shot
        
        # Return projectile parameters (position and direction)
        return (*self._position, self._direction)
        
    def update(self) -> None:
        """
        Update the tank's internal state.
        
        This method should be called each frame to handle cooldowns and other updates.
        """
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1