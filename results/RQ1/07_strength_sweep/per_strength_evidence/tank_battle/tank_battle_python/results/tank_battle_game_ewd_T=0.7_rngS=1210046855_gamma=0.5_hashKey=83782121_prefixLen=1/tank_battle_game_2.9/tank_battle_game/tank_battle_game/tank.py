"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing behaviors.
"""

from typing import Tuple, Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), direction: float = 0.0) -> None:
        """Initialize the tank with a position and direction.
        
        Args:
            position: The initial (x, y) coordinates of the tank.
            direction: The initial direction of the tank in degrees.
        """
        self._position = position
        self._direction = direction
        self._speed = 5.0  # Units per second
        self._fire_cooldown = 0.0  # Cooldown time in seconds
    
    def move(self, distance: float = 1.0) -> None:
        """Move the tank forward or backward.
        
        Args:
            distance: Distance to move (positive = forward, negative = backward).
        """
        # Calculate new position based on direction and distance
        import math
        rad = math.radians(self._direction)
        dx = distance * math.sin(rad)
        dy = distance * math.cos(rad)
        
        # Update position
        x, y = self._position
        self._position = (x + dx, y + dy)
        
        print(f"Tank moved to position: {self._position}")
    
    def fire(self) -> Optional[Tuple[float, float]]:
        """Fire a projectile from the tank.
        
        Returns:
            The position from where the projectile was fired, or None if on cooldown.
        """
        if self._fire_cooldown <= 0:
            # Reset cooldown
            self._fire_cooldown = 1.0  # 1 second cooldown
            
            # Return firing position (tank's current position)
            return self._position
        else:
            print("Tank is on fire cooldown")
            return None
    
    def rotate(self, angle: float) -> None:
        """Rotate the tank by a given angle.
        
        Args:
            angle: Angle to rotate in degrees (positive = clockwise).
        """
        self._direction = (self._direction + angle) % 360
        print(f"Tank rotated to direction: {self._direction} degrees")
    
    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the tank.
        
        Returns:
            The current (x, y) position.
        """
        return self._position
    
    def get_direction(self) -> float:
        """Get the current direction of the tank.
        
        Returns:
            The current direction in degrees.
        """
        return self._direction