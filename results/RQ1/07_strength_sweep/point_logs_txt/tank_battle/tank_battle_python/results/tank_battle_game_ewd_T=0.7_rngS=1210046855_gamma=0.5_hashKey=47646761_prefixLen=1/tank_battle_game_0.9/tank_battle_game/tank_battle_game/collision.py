"""
Collision detection module for the tank battle game.

This module implements the collision detection logic between game objects
such as tanks and projectiles.
"""

from typing import Tuple, List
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

    def detect(self, tank: Tank, projectiles: List[Projectile]) -> bool:
        """
        Detect collisions between the tank and projectiles.
        
        Args:
            tank: The tank object to check for collisions
            projectiles: List of projectile objects to check for collisions
            
        Returns:
            True if a collision is detected, False otherwise
        """
        # Get tank position
        tank_x, tank_y = tank.get_position()
        
        # Check each projectile for collision with tank
        for projectile in projectiles:
            if projectile.is_active():
                proj_x, proj_y = projectile.get_position()
                
                # Simple distance-based collision detection
                # In a real implementation, this could be more sophisticated
                distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
                # Assuming tank radius is 10 units and projectile radius is 5 units
                # So collision occurs when distance is less than 15 units
                if distance_squared < 225:  # 15^2
                    return True
                    
        return False