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
            self._direction -= 10.0  # Turn 10 degrees counter-clockwise
        if turn_right:
            self._direction += 10.0  # Turn 10 degrees clockwise
            
        # Normalize direction to [0, 360) range
        self._direction %= 360.0
        
        # Move forward or backward
        if forward:
            # Calculate movement vector
            import math
            rad = math.radians(self._direction)
            dx = self._speed * math.cos(rad)
            dy = self._speed * math.sin(rad)
            
            # Update position
            x, y = self._position
            self._position = (x + dx, y + dy)
    
    def fire(self) -> Optional[Tuple[float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            The starting position of the projectile if fired, None otherwise.
            Returns None when on cooldown.
        """
        if self._fire_cooldown <= 0:
            # Reset cooldown
            self._fire_cooldown = 30  # 30 ticks cooldown
            
            # Return projectile start position (front of tank)
            import math
            rad = math.radians(self._direction)
            front_x = self._position[0] + 20 * math.cos(rad)
            front_y = self._position[1] + 20 * math.sin(rad)
            return (front_x, front_y)
        
        # Still on cooldown
        return None
    
    def update(self) -> None:
        """
        Update tank state (e.g., reduce cooldown).
        """
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1
            
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the tank."""
        return self._position
        
    @property
    def direction(self) -> float:
        """Get the current direction of the tank."""
        return self._direction