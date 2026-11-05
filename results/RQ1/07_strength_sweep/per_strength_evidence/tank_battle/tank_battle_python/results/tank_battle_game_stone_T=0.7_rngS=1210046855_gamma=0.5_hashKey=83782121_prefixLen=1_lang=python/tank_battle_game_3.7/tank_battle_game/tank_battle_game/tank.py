"""
Tank entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple, Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """Initialize a tank with position and direction.
        
        Args:
            x: X coordinate of the tank's position (default: 0.0)
            y: Y coordinate of the tank's position (default: 0.0)
            direction: Direction the tank is facing in degrees (default: 0.0)
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._speed = 5.0
        self._fire_cooldown = 0
    
    def move(self, distance: float = 1.0) -> Tuple[float, float]:
        """Move the tank forward or backward.
        
        Args:
            distance: Distance to move (positive = forward, negative = backward)
            
        Returns:
            Tuple[float, float]: New (x, y) position after movement
        """
        import math
        
        # Calculate new position based on direction and distance
        radians = math.radians(self._direction)
        self._x += distance * math.sin(radians) * self._speed
        self._y += distance * math.cos(radians) * self._speed
        
        return (self._x, self._y)
    
    def turn(self, angle: float) -> float:
        """Turn the tank by a specified angle.
        
        Args:
            angle: Angle to turn in degrees (positive = clockwise, negative = counter-clockwise)
            
        Returns:
            float: New direction of the tank
        """
        self._direction += angle
        # Normalize direction to be within [0, 360) range
        self._direction = self._direction % 360
        return self._direction
    
    def fire(self) -> Optional[Tuple[float, float, float]]:
        """Fire a projectile from the tank.
        
        Returns:
            Optional[Tuple[float, float, float]]: Projectile parameters (x, y, direction)
            if fired, otherwise None if on cooldown
        """
        if self._fire_cooldown > 0:
            return None
            
        # Set cooldown period (e.g., 10 game ticks)
        self._fire_cooldown = 10
        
        # Return projectile parameters (position and direction)
        return (self._x, self._y, self._direction)
    
    def update(self) -> None:
        """Update tank state, including cooldowns."""
        if self._fire_cooldown > 0:
            self._fire_cooldown -= 1
    
    @property
    def position(self) -> Tuple[float, float]:
        """Get the current position of the tank.
        
        Returns:
            Tuple[float, float]: Current (x, y) position
        """
        return (self._x, self._y)
    
    @property
    def direction(self) -> float:
        """Get the current direction of the tank.
        
        Returns:
            float: Current direction in degrees
        """
        return self._direction
    
    @property
    def speed(self) -> float:
        """Get the movement speed of the tank.
        
        Returns:
            float: Movement speed
        """
        return self._speed