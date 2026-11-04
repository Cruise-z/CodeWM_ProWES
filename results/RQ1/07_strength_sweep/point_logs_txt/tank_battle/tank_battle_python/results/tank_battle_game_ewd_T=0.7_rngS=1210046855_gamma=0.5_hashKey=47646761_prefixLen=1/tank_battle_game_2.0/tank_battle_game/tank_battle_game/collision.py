"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game entities.
"""

from typing import Tuple, List, Any
import math


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between game entities
    such as tanks and projectiles.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank_position: Tuple[float, float], 
               projectile_positions: List[Tuple[float, float]], 
               projectile_active: List[bool]) -> List[bool]:
        """
        Detect collisions between tank and projectiles.
        
        Args:
            tank_position: Current position of the tank (x, y)
            projectile_positions: List of projectile positions (x, y)
            projectile_active: List indicating which projectiles are active
            
        Returns:
            List of booleans indicating which projectiles should be marked as hit
        """
        # Initialize result list
        hits = [False] * len(projectile_positions)
        
        # Get tank position
        tank_x, tank_y = tank_position
        
        # Check each active projectile
        for i, (proj_pos, active) in enumerate(zip(projectile_positions, projectile_active)):
            if not active:
                continue
                
            proj_x, proj_y = proj_pos
            
            # Calculate distance between tank and projectile
            distance = math.sqrt((tank_x - proj_x)**2 + (tank_y - proj_y)**2)
            
            # If distance is less than collision threshold, mark as hit
            # Using a simple circle collision with radius of 20 units
            if distance < 20.0:
                hits[i] = True
                
        return hits