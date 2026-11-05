"""
Tank entity module for the tank battle game.

This module implements the Tank class which handles tank movement
and firing behavior in the game.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Represents a tank in the battle game.
    
    This class encapsulates the behavior of a tank including movement
    and firing capabilities.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x: Initial X coordinate of the tank
            y: Initial Y coordinate of the tank
            direction: Initial direction of the tank in degrees
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = 1.0
        self.fire_cooldown = 0
    
    def move(self) -> None:
        """
        Move the tank based on its current direction and speed.
        
        Updates the tank's position according to its current direction
        and speed. This is a simplified movement implementation.
        """
        # Move in the current direction
        self.x += self.speed * 0.1
        self.y += self.speed * 0.1
    
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            True if the tank is ready to fire, False otherwise.
        """
        return self.fire_cooldown <= 0
    
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Creates and returns a new projectile in front of the tank
        if the tank is ready to fire.
        
        Returns:
            A new Projectile instance or None if the tank cannot fire.
        """
        if not self.can_fire():
            return None
            
        # Reset cooldown
        self.fire_cooldown = 10
        
        # Create projectile in front of tank
        projectile_x = self.x + 1.0
        projectile_y = self.y + 1.0
        return Projectile(projectile_x, projectile_y, self.direction)
    
    def update(self) -> None:
        """
        Update the tank's internal state.
        
        Handles cooldown reduction for firing capability.
        """
        if self.fire_cooldown > 0:
            self.fire_cooldown -= 1