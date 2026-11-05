"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision
detection between game objects.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_threshold: float = 1.0
    
    def detect(self, obj1_position: Tuple[float, float], 
               obj2_position: Tuple[float, float]) -> bool:
        """
        Detect collision between two objects.
        
        Args:
            obj1_position: Position of the first object as (x, y).
            obj2_position: Position of the second object as (x, y).
            
        Returns:
            bool: True if objects are colliding, False otherwise.
        """
        # Calculate distance between objects
        dx = obj1_position[0] - obj2_position[0]
        dy = obj1_position[1] - obj2_position[1]
        distance_squared = dx * dx + dy * dy
        
        # Compare with threshold squared to avoid sqrt calculation
        return distance_squared <= self._collision_threshold * self._collision_threshold