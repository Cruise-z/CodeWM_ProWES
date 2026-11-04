"""
Collision detection module for the tank battle game.

This module implements the collision detection logic for game entities.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class handles detecting collisions between game entities such as
    tanks and projectiles.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank: Tank, projectile: Projectile) -> Optional[Tuple[float, float]]:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check for collision
            projectile: The projectile object to check for collision
            
        Returns:
            A tuple containing (x, y) coordinates of the collision point,
            or None if no collision occurs
        """
        # Get tank and projectile positions
        tank_x, tank_y = tank.get_position()
        proj_x, proj_y = projectile.get_position()
        
        # Simple distance-based collision detection
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Assume tank radius is 10 units and projectile radius is 2 units
        # Collision occurs if distance is less than sum of radii (12 units)
        collision_threshold_squared = 144  # 12^2
        
        if distance_squared <= collision_threshold_squared:
            # Return collision point (midpoint between tank and projectile)
            collision_x = (tank_x + proj_x) / 2
            collision_y = (tank_y + proj_y) / 2
            return (collision_x, collision_y)
        
        return None