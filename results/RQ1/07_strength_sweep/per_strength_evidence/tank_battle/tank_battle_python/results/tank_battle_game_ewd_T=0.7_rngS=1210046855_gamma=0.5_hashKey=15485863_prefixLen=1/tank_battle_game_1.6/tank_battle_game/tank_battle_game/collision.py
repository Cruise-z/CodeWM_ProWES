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
        Detect if two rectangular objects are colliding.
        
        Args:
            obj1_pos: Position (x, y) of the first object
            obj1_size: Size (width, height) of the first object
            obj2_pos: Position (x, y) of the second object
            obj2_size: Size (width, height) of the second object
            
        Returns:
            True if the objects are colliding, False otherwise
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
                       positions: List[Tuple[float, float]],
                       sizes: List[Tuple[float, float]]) -> List[Tuple[int, int]]:
        """
        Detect all pairwise collisions between multiple objects.
        
        Args:
            positions: List of positions (x, y) for each object
            sizes: List of sizes (width, height) for each object
            
        Returns:
            List of tuples containing indices of colliding object pairs
        """
        collisions = []
        n = len(positions)
        
        for i in range(n):
            for j in range(i + 1, n):
                if self.detect(positions[i], sizes[i], positions[j], sizes[j]):
                    collisions.append((i, j))
        
        return collisions