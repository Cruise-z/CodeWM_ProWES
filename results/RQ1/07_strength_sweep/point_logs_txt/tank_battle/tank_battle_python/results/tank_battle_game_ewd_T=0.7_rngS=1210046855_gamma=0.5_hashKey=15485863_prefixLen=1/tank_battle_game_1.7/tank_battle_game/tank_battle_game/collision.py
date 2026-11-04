"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up any necessary data structures for tracking collisions.
        """
        pass
    
    def detect(self, obj1_pos: Tuple[float, float], 
               obj1_size: Tuple[float, float],
               obj2_pos: Tuple[float, float],
               obj2_size: Tuple[float, float]) -> bool:
        """
        Detect if two objects collide based on their positions and sizes.
        
        Args:
            obj1_pos: Position (x, y) of the first object
            obj1_size: Size (width, height) of the first object
            obj2_pos: Position (x, y) of the second object
            obj2_size: Size (width, height) of the second object
            
        Returns:
            True if the objects collide, False otherwise
        """
        x1, y1 = obj1_pos
        w1, h1 = obj1_size
        x2, y2 = obj2_pos
        w2, h2 = obj2_size
        
        # Simple axis-aligned bounding box collision detection
        return (x1 < x2 + w2 and
                x1 + w1 > x2 and
                y1 < y2 + h2 and
                y1 + h1 > y2)
    
    def detect_multiple(self, 
                       objects: List[Tuple[Tuple[float, float], Tuple[float, float]]]
                       ) -> List[Tuple[int, int]]:
        """
        Detect all collisions between multiple objects.
        
        Args:
            objects: List of tuples containing (position, size) for each object
            
        Returns:
            List of tuples representing colliding object pairs (index1, index2)
        """
        collisions = []
        num_objects = len(objects)
        
        for i in range(num_objects):
            for j in range(i + 1, num_objects):
                pos1, size1 = objects[i]
                pos2, size2 = objects[j]
                
                if self.detect(pos1, size1, pos2, size2):
                    collisions.append((i, j))
        
        return collisions