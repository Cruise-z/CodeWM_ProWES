"""
Projectile movement and interaction module for the tank battle game.

This module defines the Projectile class which handles projectile movement
and interaction logic within the game.
"""

from typing import Tuple
import math


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x (float): Initial x coordinate of the projectile
            y (float): Initial y coordinate of the projectile
            direction (float): Initial direction of the projectile in degrees
            speed (float): Speed of the projectile
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = speed
        self.active = True
    
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        """
        # Calculate movement vector based on direction
        angle_rad = math.radians(self.direction)
        dx = math.cos(angle_rad) * self.speed
        dy = math.sin(angle_rad) * self.speed
        
        # Update position
        self.x += dx
        self.y += dy
    
    def interact(self, other_objects: list) -> bool:
        """
        Handle interactions with other game objects.
        
        Args:
            other_objects (list): List of other game objects to interact with
            
        Returns:
            bool: True if the projectile should be removed, False otherwise
        """
        # For now, we'll just check if the projectile is out of bounds
        # In a more complex implementation, this would check collisions with tanks, walls, etc.
        
        # Simple boundary check - remove if projectile goes off screen
        # Assuming screen boundaries are -1000 to 1000 in both dimensions
        if self.x < -1000 or self.x > 1000 or self.y < -1000 or self.y > 1000:
            self.active = False
            return True
        
        # Check collision with other objects (simplified)
        for obj in other_objects:
            if hasattr(obj, 'x') and hasattr(obj, 'y'):
                # Simple distance-based collision detection
                distance = math.sqrt((self.x - obj.x)**2 + (self.y - obj.y)**2)
                # Assume collision radius of 20 units for simplicity
                if distance < 20:
                    self.active = False
                    return True
        
        return False