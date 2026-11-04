"""
Tank entity module for the tank battle game.

This module implements the Tank class which handles tank movement
and firing behavior.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Represents a tank in the battle game.
    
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
        
    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the tank by given deltas.
        
        Args:
            dx: Change in x-coordinate
            dy: Change in y-coordinate
        """
        self.x += dx
        self.y += dy
        
    def can_fire(self) -> bool:
        """
        Determine if the tank can fire a projectile.
        
        Returns:
            True if the tank has sufficient resources to fire, False otherwise.
        """
        # For now, we'll assume the tank can always fire
        # In a more complex implementation, this might check ammo or cooldown
        return True
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            A new Projectile instance if firing was successful, None otherwise.
        """
        # Create and return a new projectile at the tank's current position
        return Projectile(self.x, self.y)