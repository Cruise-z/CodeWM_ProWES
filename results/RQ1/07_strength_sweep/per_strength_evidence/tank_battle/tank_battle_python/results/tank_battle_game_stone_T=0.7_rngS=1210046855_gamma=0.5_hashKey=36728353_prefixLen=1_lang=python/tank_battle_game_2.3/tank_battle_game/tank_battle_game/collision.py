"""
Collision detection module for the tank battle game.

This module implements the collision checking logic between game entities,
such as tanks and projectiles.
"""

from typing import Tuple, List, Optional


class Collision:
    """Handles collision detection between game entities."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, tank_position: Tuple[float, float], 
               projectile_positions: List[Tuple[float, float]]) -> Optional[Tuple[int, int]]:
        """Detect collisions between tank and projectiles.
        
        Args:
            tank_position: The (x, y) position of the tank.
            projectile_positions: List of (x, y) positions of active projectiles.
            
        Returns:
            A tuple (tank_index, projectile_index) if a collision is detected,
            None if no collision occurs.
        """
        tank_x, tank_y = tank_position
        
        # Check each projectile for collision with tank
        for i, (proj_x, proj_y) in enumerate(projectile_positions):
            # Simple distance-based collision detection
            distance_squared = (tank_x - proj_x) ** 2 + (tank_y - proj_y) ** 2
            # Using a small threshold for collision detection
            if distance_squared < 1.0:
                return (0, i)  # Assuming tank index is 0 and projectile index is i
                
        return None