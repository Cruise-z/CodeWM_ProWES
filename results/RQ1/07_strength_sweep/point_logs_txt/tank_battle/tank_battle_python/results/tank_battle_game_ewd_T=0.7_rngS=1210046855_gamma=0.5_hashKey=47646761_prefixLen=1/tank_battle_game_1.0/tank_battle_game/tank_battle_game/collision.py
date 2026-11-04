"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects
such as tanks and projectiles.
"""

from typing import Tuple, List, Optional
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile


class Collision:
    """
    Collision detection class for the tank battle game.
    
    This class provides methods to detect collisions between different
    game entities like tanks and projectiles.
    """

    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass

    def detect(self, tank: Tank, projectile: Projectile) -> Optional[Tuple[float, float]]:
        """
        Detect collision between tank and projectile.
        
        Args:
            tank: The tank object to check collision with
            projectile: The projectile object to check collision with
            
        Returns:
            A tuple containing (x, y) coordinates of the collision point,
            or None if no collision occurred
        """
        # Get tank and projectile positions
        tank_x, tank_y = tank.get_position()
        proj_x, proj_y = projectile.get_position()
        
        # Simple distance-based collision detection
        # Calculate Euclidean distance between tank and projectile
        distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
        
        # Define collision threshold (radius sum)
        # Assuming tank radius = 10 and projectile radius = 5
        collision_threshold_squared = (10 + 5) ** 2
        
        # If distance is less than or equal to collision threshold
        if distance_squared <= collision_threshold_squared:
            return (proj_x, proj_y)
            
        return None