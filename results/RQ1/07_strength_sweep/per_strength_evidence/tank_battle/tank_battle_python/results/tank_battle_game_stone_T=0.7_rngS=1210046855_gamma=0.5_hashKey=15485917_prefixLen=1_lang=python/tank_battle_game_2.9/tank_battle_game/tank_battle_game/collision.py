"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities.
"""

from typing import Tuple


class Collision:
    """
    Handles collision detection between game entities.
    
    This class provides methods to detect if two game objects have collided.
    """

    def detect(self, obj1_position: Tuple[float, float], 
               obj2_position: Tuple[float, float], 
               obj1_radius: float = 1.0, 
               obj2_radius: float = 1.0) -> bool:
        """
        Detect collision between two circular objects.
        
        Args:
            obj1_position: Position of the first object as (x, y) tuple.
            obj2_position: Position of the second object as (x, y) tuple.
            obj1_radius: Radius of the first object (default: 1.0).
            obj2_radius: Radius of the second object (default: 1.0).
            
        Returns:
            bool: True if objects are colliding, False otherwise.
        """
        # Calculate distance between the two objects
        dx = obj1_position[0] - obj2_position[0]
        dy = obj1_position[1] - obj2_position[1]
        distance_squared = dx * dx + dy * dy
        
        # Calculate sum of radii
        radii_sum = obj1_radius + obj2_radius
        
        # Check if distance is less than or equal to sum of radii
        return distance_squared <= radii_sum * radii_sum