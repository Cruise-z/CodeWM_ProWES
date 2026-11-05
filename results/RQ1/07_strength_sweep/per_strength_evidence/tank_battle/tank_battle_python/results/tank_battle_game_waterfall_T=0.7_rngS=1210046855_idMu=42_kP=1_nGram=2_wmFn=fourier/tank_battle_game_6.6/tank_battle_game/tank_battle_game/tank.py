"""
Tank entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Tank entity class representing a player-controlled tank in the game.
    
    This class handles tank movement, firing mechanics, and position tracking.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, health: int = 100) -> None:
        """
        Initialize a tank with default or specified properties.
        
        Args:
            x (float): Initial X coordinate of the tank. Defaults to 0.0.
            y (float): Initial Y coordinate of the tank. Defaults to 0.0.
            health (int): Initial health points of the tank. Defaults to 100.
        """
        self.x: float = x
        self.y: float = y
        self.health: int = health
        self._last_fired_time: float = 0.0
        self._fire_cooldown: float = 0.5  # seconds
    
    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the tank by specified deltas.
        
        Args:
            dx (float): Change in X coordinate. Defaults to 0.0.
            dy (float): Change in Y coordinate. Defaults to 0.0.
        """
        self.x += dx
        self.y += dy
    
    def can_fire(self, current_time: float = 0.0) -> bool:
        """
        Check if the tank can fire a projectile based on cooldown.
        
        Args:
            current_time (float): Current timestamp. Defaults to 0.0.
            
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return current_time - self._last_fired_time >= self._fire_cooldown
    
    def fire(self, current_time: float = 0.0) -> Optional[Projectile]:
        """
        Fire a projectile from the tank if possible.
        
        Args:
            current_time (float): Current timestamp. Defaults to 0.0.
            
        Returns:
            Optional[Projectile]: New projectile instance if fired, None otherwise.
        """
        if self.can_fire(current_time):
            self._last_fired_time = current_time
            # Create a projectile at the tank's current position
            return Projectile(self.x, self.y)
        return None