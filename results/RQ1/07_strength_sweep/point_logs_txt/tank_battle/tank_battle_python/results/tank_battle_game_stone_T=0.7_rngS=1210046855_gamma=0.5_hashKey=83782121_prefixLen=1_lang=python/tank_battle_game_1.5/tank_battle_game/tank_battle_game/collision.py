"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game objects like tanks and projectiles.
"""

from typing import Tuple, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self._collision_distance = 10.0  # Default distance for collision detection
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> List[bool]:
        """
        Detect collisions between the tank and a list of projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: A list of projectile objects to check for collisions
            
        Returns:
            A list of boolean values indicating whether each projectile has collided
            with the tank. True means collision detected, False means no collision.
        """
        # Get tank position for comparison
        tank_position = tank._position
        
        # Initialize result list
        collisions = []
        
        # Check each projectile for collision with the tank
        for projectile in projectiles:
            # Get projectile position
            projectile_position = projectile._position
            
            # Calculate distance between tank and projectile
            distance = self._calculate_distance(tank_position, projectile_position)
            
            # Check if distance is less than collision threshold
            collision_detected = distance <= self._collision_distance
            
            collisions.append(collision_detected)
        
        return collisions
    
    def _calculate_distance(self, pos1: Tuple[float, float], pos2: Tuple[float, float]) -> float:
        """
        Calculate the Euclidean distance between two points.
        
        Args:
            pos1: First point as (x, y) tuple
            pos2: Second point as (x, y) tuple
            
        Returns:
            The Euclidean distance between the two points.
        """
        # Calculate squared differences
        dx = pos1[0] - pos2[0]
        dy = pos1[1] - pos2[1]
        
        # Return square root of sum of squares
        return (dx * dx + dy * dy) ** 0.5