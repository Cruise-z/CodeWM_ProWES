"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, health: int = 100) -> None:
        """
        Initialize a tank with position and health.
        
        Args:
            x (float): Initial x-coordinate of the tank.
            y (float): Initial y-coordinate of the tank.
            health (int): Initial health points of the tank.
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
            dx (float): Change in x-coordinate.
            dy (float): Change in y-coordinate.
        """
        self.x += dx
        self.y += dy
    
    def can_fire(self, current_time: float = 0.0) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Args:
            current_time (float): Current time in seconds.
            
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return current_time - self._last_fired_time >= self._fire_cooldown
    
    def fire(self, current_time: float = 0.0) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Args:
            current_time (float): Current time in seconds.
            
        Returns:
            Optional[Projectile]: New projectile instance or None if cannot fire.
        """
        if not self.can_fire(current_time):
            return None
            
        self._last_fired_time = current_time
        return Projectile(self.x, self.y)