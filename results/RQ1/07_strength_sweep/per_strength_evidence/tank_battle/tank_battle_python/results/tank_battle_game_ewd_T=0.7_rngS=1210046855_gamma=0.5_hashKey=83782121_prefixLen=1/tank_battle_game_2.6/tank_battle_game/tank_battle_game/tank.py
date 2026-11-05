"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank entity in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, health: int = 100) -> None:
        """Initialize a tank with position and health.
        
        Args:
            x: Initial x-coordinate of the tank
            y: Initial y-coordinate of the tank
            health: Initial health points of the tank
        """
        self._x: float = x
        self._y: float = y
        self._health: int = health
        self._last_fired_time: float = 0.0
        self._fire_cooldown: float = 1.0  # seconds
        
    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """Move the tank by the given delta values.
        
        Args:
            dx: Change in x-coordinate
            dy: Change in y-coordinate
        """
        self._x += dx
        self._y += dy
        
    def can_fire(self, current_time: float = 0.0) -> bool:
        """Check if the tank can fire a projectile.
        
        Args:
            current_time: Current timestamp
            
        Returns:
            True if the tank can fire, False otherwise
        """
        return current_time - self._last_fired_time >= self._fire_cooldown
        
    def fire(self, current_time: float = 0.0) -> Optional[Projectile]:
        """Fire a projectile from the tank.
        
        Args:
            current_time: Current timestamp
            
        Returns:
            A new Projectile instance if fired successfully, None otherwise
        """
        if self.can_fire(current_time):
            self._last_fired_time = current_time
            return Projectile(self._x, self._y)
        return None
        
    def get_position(self) -> tuple[float, float]:
        """Get the current position of the tank.
        
        Returns:
            Tuple containing (x, y) coordinates
        """
        return (self._x, self._y)
        
    def get_health(self) -> int:
        """Get the current health of the tank.
        
        Returns:
            Health points of the tank
        """
        return self._health
        
    def take_damage(self, damage: int) -> None:
        """Apply damage to the tank.
        
        Args:
            damage: Amount of damage to apply
        """
        self._health -= damage
        if self._health < 0:
            self._health = 0