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
        self.rotation_speed = 3.0
    
    def move(self, forward: bool = True) -> None:
        """
        Move the tank forward or backward.
        
        Args:
            forward (bool): If True, move forward; if False, move backward
        """
        # Calculate movement vector based on direction
        import math
        angle_rad = math.radians(self.direction)
        dx = math.cos(angle_rad) * self.speed * (1 if forward else -1)
        dy = math.sin(angle_rad) * self.speed * (1 if forward else -1)
        
        # Update position
        self.x += dx
        self.y += dy
    
    def turn(self, left: bool = True) -> None:
        """
        Rotate the tank left or right.
        
        Args:
            left (bool): If True, rotate left; if False, rotate right
        """
        rotation = self.rotation_speed * (1 if left else -1)
        self.direction += rotation
        
        # Normalize direction to [0, 360) range
        self.direction %= 360
    
    def fire(self) -> Optional[Tuple[float, float, float]]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Tuple[float, float, float]]: Projectile parameters (x, y, direction)
                                                 or None if no projectile can be fired
        """
        # For simplicity, we'll just return the current tank position and direction
        # In a real implementation, this might create a new projectile object
        import math
        angle_rad = math.radians(self.direction)
        projectile_x = self.x + math.cos(angle_rad) * 20
        projectile_y = self.y + math.sin(angle_rad) * 20
        
        return (projectile_x, projectile_y, self.direction)