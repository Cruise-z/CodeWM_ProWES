"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for the game.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_threshold = 10.0  # Default distance threshold for collisions
    
    def detect(self, tank: Tank, projectile: Projectile) -> Optional[bool]:
        """
        Detect collisions between the tank and projectile.
        
        Args:
            tank: The tank object to check for collisions
            projectile: The projectile object to check for collisions
            
        Returns:
            bool: True if a collision is detected, False otherwise.
                  None if collision detection could not be performed.
        """
        # In a real implementation, this would calculate the distance
        # between the tank and projectile positions and compare it
        # to the collision threshold
        
        # For now, we'll simulate a simple collision detection
        # based on some arbitrary conditions
        if self._calculate_distance(tank, projectile) < self._collision_threshold:
            return True
        return False
    
    def _calculate_distance(self, tank: Tank, projectile: Projectile) -> float:
        """
        Calculate the Euclidean distance between tank and projectile.
        
        Args:
            tank: The tank object
            projectile: The projectile object
            
        Returns:
            float: The distance between the tank and projectile.
        """
        # Get positions from tank and projectile
        tank_x, tank_y = tank.get_position()
        proj_x, proj_y = projectile.get_position()
        
        # Calculate Euclidean distance
        dx = tank_x - proj_x
        dy = tank_y - proj_y
        return (dx * dx + dy * dy) ** 0.5


# Additional helper methods that might be needed for more complex collision detection
class CollisionDetector:
    """Advanced collision detection utilities."""
    
    @staticmethod
    def get_collision_bounds(entity_x: float, entity_y: float, size: float = 10.0) -> Tuple[float, float, float, float]:
        """
        Get bounding box coordinates for an entity.
        
        Args:
            entity_x: X coordinate of the entity
            entity_y: Y coordinate of the entity
            size: Size parameter to determine bounding box extent (default: 10.0)
            
        Returns:
            Tuple of (min_x, min_y, max_x, max_y) representing the bounding box
        """
        half_size = size / 2.0
        return (entity_x - half_size, entity_y - half_size,
                entity_x + half_size, entity_y + half_size)
    
    @staticmethod
    def boxes_intersect(box1: Tuple[float, float, float, float], 
                       box2: Tuple[float, float, float, float]) -> bool:
        """
        Check if two bounding boxes intersect.
        
        Args:
            box1: First bounding box as (min_x, min_y, max_x, max_y)
            box2: Second bounding box as (min_x, min_y, max_x, max_y)
            
        Returns:
            bool: True if the boxes intersect, False otherwise
        """
        x1_min, y1_min, x1_max, y1_max = box1
        x2_min, y2_min, x2_max, y2_max = box2
        
        return not (x1_max < x2_min or x2_max < x1_min or 
                   y1_max < y2_min or y2_max < y1_min)