"""
Collision detection module for the tank battle game.

This module implements the Collision class which handles collision detection logic
between game entities.
"""

from typing import Tuple, List


class Collision:
    """Handles collision detection between game entities."""

    def detect(self, tank_position: Tuple[float, float], 
               projectile_position: Tuple[float, float],
               target_positions: List[Tuple[float, float]]) -> bool:
        """
        Detect if a collision occurs between the projectile and any targets.
        
        Args:
            tank_position: The position of the tank as (x, y) coordinates.
            projectile_position: The position of the projectile as (x, y) coordinates.
            target_positions: A list of target positions as (x, y) coordinates.
            
        Returns:
            bool: True if a collision is detected, False otherwise.
        """
        # Simple distance-based collision detection
        # In a real implementation, this would be more sophisticated
        projectile_x, projectile_y = projectile_position
        tank_x, tank_y = tank_position
        
        # Check if projectile is near the tank (simple proximity check)
        distance_to_tank = ((projectile_x - tank_x) ** 2 + (projectile_y - tank_y) ** 2) ** 0.5
        if distance_to_tank < 1.0:  # Threshold for collision
            return True
            
        # Check if projectile hits any targets
        for target_x, target_y in target_positions:
            distance_to_target = ((projectile_x - target_x) ** 2 + (projectile_y - target_y) ** 2) ** 0.5
            if distance_to_target < 1.0:  # Threshold for collision
                return True
                
        return False