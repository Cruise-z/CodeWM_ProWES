"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like tanks and projectiles.
"""

from typing import Tuple, Optional
import math


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, obj1: object, obj2: object, threshold: float = 10.0) -> bool:
        """Detect collision between two objects.
        
        Args:
            obj1: First object to check collision with
            obj2: Second object to check collision with
            threshold: Distance threshold for collision detection (default: 10.0)
            
        Returns:
            bool: True if objects are colliding, False otherwise
        """
        # Get positions of both objects
        pos1 = getattr(obj1, 'position', None)
        pos2 = getattr(obj2, 'position', None)
        
        # If either object doesn't have a position attribute, return False
        if pos1 is None or pos2 is None:
            return False
        
        # Calculate distance between objects
        x1, y1 = pos1
        x2, y2 = pos2
        distance = math.sqrt((x2 - x1)**2 + (y2 - y1)**2)
        
        # Check if distance is less than threshold
        return distance < threshold
    
    def detect_projectile_tank(self, projectile: object, tank: object) -> bool:
        """Detect collision between a projectile and a tank.
        
        Args:
            projectile: The projectile object
            tank: The tank object
            
        Returns:
            bool: True if projectile and tank are colliding, False otherwise
        """
        return self.detect(projectile, tank)
    
    def detect_projectile_projectile(self, proj1: object, proj2: object) -> bool:
        """Detect collision between two projectiles.
        
        Args:
            proj1: First projectile object
            proj2: Second projectile object
            
        Returns:
            bool: True if projectiles are colliding, False otherwise
        """
        return self.detect(proj1, proj2)
    
    def detect_tank_tank(self, tank1: object, tank2: object) -> bool:
        """Detect collision between two tanks.
        
        Args:
            tank1: First tank object
            tank2: Second tank object
            
        Returns:
            bool: True if tanks are colliding, False otherwise
        """
        return self.detect(tank1, tank2)