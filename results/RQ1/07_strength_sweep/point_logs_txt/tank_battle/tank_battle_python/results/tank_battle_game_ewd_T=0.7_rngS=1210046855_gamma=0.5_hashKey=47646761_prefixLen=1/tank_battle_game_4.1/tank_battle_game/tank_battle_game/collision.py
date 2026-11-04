"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection
between game entities such as tanks and projectiles.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between different game entities
    and handle the appropriate responses.
    """
    
    def __init__(self) -> None:
        """
        Initialize the collision detector.
        
        Sets up the collision detection system with default parameters.
        """
        # Default collision radius for entities
        self._collision_radius = 20.0
    
    def detect(self, tank: Tank, projectiles: List[Projectile]) -> Optional[Tuple[Tuple[float, float], Tuple[float, float]]]:
        """
        Detect collisions between a tank and multiple projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: List of projectile objects to check for collisions
            
        Returns:
            A tuple containing (tank_position, projectile_position) if a collision 
            is detected, otherwise None
        """
        # Get tank position
        tank_position = tank._position  # Accessing private attribute for simplicity
        
        # Check each projectile for collision with the tank
        for projectile in projectiles:
            if not projectile.is_active():
                continue
                
            # Get projectile position
            projectile_position = projectile.get_position()
            
            # Calculate distance between tank and projectile
            dx = tank_position[0] - projectile_position[0]
            dy = tank_position[1] - projectile_position[1]
            distance_squared = dx * dx + dy * dy
            
            # Compare with collision radius squared to avoid sqrt calculation
            collision_distance_squared = self._collision_radius * self._collision_radius
            
            if distance_squared <= collision_distance_squared:
                # Collision detected
                return (tank_position, projectile_position)
        
        # No collision detected
        return None
    
    def detect_projectile_projectile(self, projectiles: List[Projectile]) -> Optional[Tuple[Tuple[float, float], Tuple[float, float]]]:
        """
        Detect collisions between projectiles.
        
        Args:
            projectiles: List of projectile objects to check for collisions
            
        Returns:
            A tuple containing (projectile1_position, projectile2_position) if a 
            collision is detected between two projectiles, otherwise None
        """
        # Check each pair of projectiles for collision
        for i, proj1 in enumerate(projectiles):
            if not proj1.is_active():
                continue
                
            pos1 = proj1.get_position()
            
            for j, proj2 in enumerate(projectiles[i+1:], i+1):
                if not proj2.is_active():
                    continue
                    
                pos2 = proj2.get_position()
                
                # Calculate distance between projectiles
                dx = pos1[0] - pos2[0]
                dy = pos1[1] - pos2[1]
                distance_squared = dx * dx + dy * dy
                
                # Compare with collision radius squared
                collision_distance_squared = self._collision_radius * self._collision_radius
                
                if distance_squared <= collision_distance_squared:
                    # Collision detected between two projectiles
                    return (pos1, pos2)
        
        # No collision detected
        return None