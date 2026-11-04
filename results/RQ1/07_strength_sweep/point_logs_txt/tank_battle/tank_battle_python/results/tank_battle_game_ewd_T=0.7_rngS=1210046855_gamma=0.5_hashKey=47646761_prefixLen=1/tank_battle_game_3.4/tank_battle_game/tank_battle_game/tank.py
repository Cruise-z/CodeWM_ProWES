"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Tank entity class representing a player-controlled tank.
    
    This class handles tank movement, firing mechanics, and position tracking.
    """

    def __init__(self, x: float = 0.0, y: float = 0.0) -> None:
        """
        Initialize the tank with optional starting position.
        
        Args:
            x: Initial X coordinate of the tank (default: 0.0)
            y: Initial Y coordinate of the tank (default: 0.0)
        """
        self._x: float = x
        self._y: float = y
        self._health: int = 100
        self._last_fired_time: float = 0.0
        self._fire_cooldown: float = 1.0  # seconds between shots

    def move(self, dx: float = 0.0, dy: float = 0.0) -> None:
        """
        Move the tank by the specified delta values.
        
        Args:
            dx: Change in X coordinate
            dy: Change in Y coordinate
        """
        self._x += dx
        self._y += dy

    def can_fire(self, current_time: float = 0.0) -> bool:
        """
        Check if the tank can fire a projectile based on cooldown.
        
        Args:
            current_time: Current game time in seconds
            
        Returns:
            True if tank can fire, False otherwise
        """
        return current_time - self._last_fired_time >= self._fire_cooldown

    def fire(self, current_time: float = 0.0) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Args:
            current_time: Current game time in seconds
            
        Returns:
            New projectile instance if fired, None otherwise
        """
        if self.can_fire(current_time):
            self._last_fired_time = current_time
            return Projectile(self._x, self._y)
        return None

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            Tuple containing (x, y) coordinates
        """
        return (self._x, self._y)

    def get_health(self) -> int:
        """
        Get the current health of the tank.
        
        Returns:
            Current health value
        """
        return self._health

    def take_damage(self, damage: int) -> None:
        """
        Apply damage to the tank.
        
        Args:
            damage: Amount of damage to apply
        """
        self._health -= damage
        if self._health < 0:
            self._health = 0