"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game objects
such as tanks and projectiles.
"""

from typing import Tuple, List, Union
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up default parameters for collision detection.
        """
        self.collision_distance = 20.0
    
    def detect_tank_projectile(self, tank: Tank, projectile: Projectile) -> bool:
        """
        Detect collision between a tank and a projectile.
        
        Args:
            tank (Tank): The tank object to check collision with
            projectile (Projectile): The projectile object to check collision with
            
        Returns:
            bool: True if collision occurs, False otherwise
        """
        # Calculate distance between tank and projectile
        dx = tank.x - projectile.x
        dy = tank.y - projectile.y
        distance = (dx ** 2 + dy ** 2) ** 0.5
        
        # Check if distance is less than collision threshold
        return distance < self.collision_distance
    
    def detect_projectile_boundary(self, projectile: Projectile) -> bool:
        """
        Detect if a projectile has hit the boundary.
        
        Args:
            projectile (Projectile): The projectile to check
            
        Returns:
            bool: True if projectile hits boundary, False otherwise
        """
        # Check if projectile is out of bounds (assuming 1000x1000 game area)
        return (projectile.x < 0 or projectile.x > 1000 or 
                projectile.y < 0 or projectile.y > 1000)
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> List[int]:
        """
        Detect all collisions between tank and multiple projectiles.
        
        Args:
            tank (Tank): The tank to check collisions for
            projectiles (List[Projectile]): List of projectiles to check
            
        Returns:
            List[int]: List of indices of projectiles that collided with the tank
        """
        collided_indices = []
        
        for i, projectile in enumerate(projectiles):
            if self.detect_tank_projectile(tank, projectile):
                collided_indices.append(i)
                
        return collided_indices