"""
Tank entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Represents a tank entity in the battle game.
    
    This class encapsulates the behavior of a tank including movement
    and firing capabilities.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, health: int = 100) -> None:
        """
        Initialize a tank with position and health.
        
        Args:
            x: Initial x-coordinate of the tank
            y: Initial y-coordinate of the tank
            health: Initial health points of the tank
        """
        self.x: float = x
        self.y: float = y
        self.health: int = health
        self._last_fired_time: float = 0.0
        self._fire_cooldown: float = 1.0  # seconds
    
    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the tank by given deltas.
        
        Args:
            dx: Change in x-coordinate
            dy: Change in y-coordinate
        """
        self.x += dx
        self.y += dy
    
    def can_fire(self, current_time: float = 0.0) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Args:
            current_time: Current timestamp for cooldown checking
            
        Returns:
            True if tank can fire, False otherwise
        """
        return current_time - self._last_fired_time >= self._fire_cooldown
    
    def fire(self, current_time: float = 0.0) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Args:
            current_time: Current timestamp for cooldown tracking
            
        Returns:
            New projectile instance if fired, None otherwise
        """
        if self.can_fire(current_time):
            self._last_fired_time = current_time
            # Create projectile at tank's position
            return Projectile(self.x, self.y)
        return None