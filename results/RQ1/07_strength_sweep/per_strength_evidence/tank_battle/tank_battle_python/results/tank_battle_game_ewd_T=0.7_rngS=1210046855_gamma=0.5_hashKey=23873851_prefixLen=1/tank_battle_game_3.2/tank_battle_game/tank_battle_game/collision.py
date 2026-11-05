"""Collision detection module for the tank battle game."""

from typing import Tuple


class Collision:
    """Handles collision detection between game entities."""
    
    def detect(self, tank_position: Tuple[int, int], projectile_position: Tuple[int, int]) -> bool:
        """Detect if a collision occurs between tank and projectile.
        
        Args:
            tank_position: The current position of the tank.
            projectile_position: The current position of the projectile.
            
        Returns:
            bool: True if collision is detected, False otherwise.
        """
        # Simple point-based collision detection
        return tank_position == projectile_position