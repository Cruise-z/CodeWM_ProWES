"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game objects
such as tanks and projectiles.
"""

from typing import Tuple, List, Any
import math


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self.collision_radius = 20.0
    
    def detect(self, obj1: Any, obj2: Any) -> bool:
        """
        Detect collision between two game objects.
        
        Args:
            obj1 (Any): First game object with x and y attributes
            obj2 (Any): Second game object with x and y attributes
            
        Returns:
            bool: True if objects are colliding, False otherwise
        """
        # Check if both objects have required attributes
        if not hasattr(obj1, 'x') or not hasattr(obj1, 'y'):
            raise AttributeError("Object 1 must have x and y attributes")
        if not hasattr(obj2, 'x') or not hasattr(obj2, 'y'):
            raise AttributeError("Object 2 must have x and y attributes")
        
        # Calculate distance between objects
        dx = obj1.x - obj2.x
        dy = obj1.y - obj2.y
        distance = math.sqrt(dx**2 + dy**2)
        
        # Check if distance is less than sum of collision radii
        return distance < self.collision_radius * 2
    
    def detect_projectile_tank_collision(self, projectile: Any, tank: Any) -> bool:
        """
        Detect collision between a projectile and a tank.
        
        Args:
            projectile (Any): Projectile object with x and y attributes
            tank (Any): Tank object with x and y attributes
            
        Returns:
            bool: True if projectile and tank are colliding, False otherwise
        """
        return self.detect(projectile, tank)
    
    def detect_projectile_wall_collision(self, projectile: Any) -> bool:
        """
        Detect collision between a projectile and game boundaries.
        
        Args:
            projectile (Any): Projectile object with x and y attributes
            
        Returns:
            bool: True if projectile is out of bounds, False otherwise
        """
        # Define game boundaries
        min_x, max_x = -1000.0, 1000.0
        min_y, max_y = -1000.0, 1000.0
        
        # Check if projectile is outside boundaries
        return (projectile.x < min_x or projectile.x > max_x or 
                projectile.y < min_y or projectile.y > max_y)
    
    def get_collision_info(self, obj1: Any, obj2: Any) -> Tuple[bool, float]:
        """
        Get detailed collision information between two objects.
        
        Args:
            obj1 (Any): First game object with x and y attributes
            obj2 (Any): Second game object with x and y attributes
            
        Returns:
            Tuple[bool, float]: (is_colliding, distance_between_objects)
        """
        # Check if both objects have required attributes
        if not hasattr(obj1, 'x') or not hasattr(obj1, 'y'):
            raise AttributeError("Object 1 must have x and y attributes")
        if not hasattr(obj2, 'x') or not hasattr(obj2, 'y'):
            raise AttributeError("Object 2 must have x and y attributes")
        
        # Calculate distance between objects
        dx = obj1.x - obj2.x
        dy = obj1.y - obj2.y
        distance = math.sqrt(dx**2 + dy**2)
        
        # Check if objects are colliding
        is_colliding = distance < self.collision_radius * 2
        
        return (is_colliding, distance)