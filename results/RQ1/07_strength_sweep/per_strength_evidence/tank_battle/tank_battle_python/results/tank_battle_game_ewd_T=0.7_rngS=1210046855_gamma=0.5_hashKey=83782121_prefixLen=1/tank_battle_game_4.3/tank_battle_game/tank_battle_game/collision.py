"""
Collision detection module for the tank battle game.

This module implements collision detection logic between game objects.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile
from tank_battle_game.tank import Tank


class Collision:
    """Handles collision detection between game objects."""
    
    def __init__(self) -> None:
        """Initialize the collision detector."""
        pass
    
    def detect(self, projectile: Optional[Projectile], tank: Optional[Tank]) -> bool:
        """Detect collision between a projectile and a tank.
        
        Args:
            projectile: The projectile to check for collision
            tank: The tank to check for collision
            
        Returns:
            True if a collision is detected, False otherwise
        """
        # Check if both objects exist
        if not projectile or not tank:
            return False
        
        # Check if projectile is active
        if not projectile.is_active():
            return False
        
        # Simple collision detection based on position
        # In a real implementation, this would use more sophisticated collision detection
        proj_x, proj_y = projectile.get_position()
        tank_x, tank_y = tank.get_position()
        
        # Collision occurs if projectile and tank are at the same position
        # (or very close, for a more realistic implementation)
        return abs(proj_x - tank_x) < 1.0 and abs(proj_y - tank_y) < 1.0