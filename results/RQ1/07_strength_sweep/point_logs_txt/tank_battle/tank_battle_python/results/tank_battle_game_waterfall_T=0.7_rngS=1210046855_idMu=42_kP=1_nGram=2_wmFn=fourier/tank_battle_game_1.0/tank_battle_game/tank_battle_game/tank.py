"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Tuple, Optional


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x (float): Initial x coordinate of the tank
            y (float): Initial y coordinate of the tank
            direction (float): Initial direction of the tank in degrees
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = 5.0
        self.fire_cooldown = 0
    
    def move(self, dx: float, dy: float) -> None:
        """
        Move the tank by given deltas.
        
        Args:
            dx (float): Change in x coordinate
            dy (float): Change in y coordinate
        """
        self.x += dx
        self.y += dy
    
    def turn(self, angle: float) -> None:
        """
        Turn the tank by a given angle.
        
        Args:
            angle (float): Angle to turn the tank (in degrees)
        """
        self.direction += angle
    
    def fire(self) -> Optional[Tuple[float, float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Tuple[float, float, float]]: Projectile parameters (x, y, direction)
            if fired, None otherwise
        """
        if self.fire_cooldown <= 0:
            self.fire_cooldown = 30  # Cooldown frames
            return (self.x, self.y, self.direction)
        return None
    
    def update(self) -> None:
        """
        Update the tank's state.
        
        This method should be called every frame to handle cooldowns and other updates.
        """
        if self.fire_cooldown > 0:
            self.fire_cooldown -= 1