"""
Collision detection module for the tank battle game.

This module implements the collision detection rules for projectiles
and other game entities.
"""

from tank_battle_game.projectile import Projectile


class Collision:
    """Handles collision detection logic for the tank battle game."""
    
    def detect(self, projectile: Projectile) -> bool:
        """
        Detect if a projectile has collided with something.
        
        Args:
            projectile: The projectile to check for collisions
            
        Returns:
            bool: True if a collision is detected, False otherwise
        """
        # In a more complex implementation, this would check against
        # various game elements like tanks, walls, or obstacles
        # For now, we'll consider a collision if the projectile is off-screen
        return projectile.is_off_screen()