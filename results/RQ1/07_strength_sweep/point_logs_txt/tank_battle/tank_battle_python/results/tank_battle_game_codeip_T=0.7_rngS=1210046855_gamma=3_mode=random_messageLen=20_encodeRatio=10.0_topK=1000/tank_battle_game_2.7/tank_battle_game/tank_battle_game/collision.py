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
            Tuple of (left, right, top, bottom) coordinates of the bounding box
        """
        half_size = size / 2.0
        return (entity_x - half_size, entity_x + half_size,
                entity_y - half_size, entity_y + half_size)
    
    @staticmethod
    def boxes_intersect(left1: float, right1: float, top1: float, bottom1: float,
                       left2: float, right2: float, top2: float, bottom2: float) -> bool:
        """
        Check if two bounding boxes intersect.
        
        Args:
            left1, right1, top1, bottom1: Coordinates of first bounding box
            left2, right2, top2, bottom2: Coordinates of second bounding box
            
        Returns:
            bool: True if the boxes intersect, False otherwise
        """
        return not (right1 < left2 or right2 < left1 or bottom1 < top2 or bottom2 < top1)