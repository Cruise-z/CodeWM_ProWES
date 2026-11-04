"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """
    Tank entity class representing a player-controlled tank.
    
    This class handles tank movement and firing behavior.
    """

    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self._x: float = 0.0
        self._y: float = 0.0
        self._health: int = 100
        self._last_fired_time: float = 0.0
        self._fire_cooldown: float = 1.0  # seconds

    def move(self) -> None:
        """
        Move the tank based on current controls.
        
        This method would typically handle input processing and position updates.
        For this implementation, we'll simulate basic movement.
        """
        # In a real implementation, this would process input and update position
        # For now, we'll just simulate some movement
        self._x += 1.0
        self._y += 1.0

    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        # Simplified cooldown logic
        return True

    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile instance if fired, None otherwise.
        """
        if self.can_fire():
            # Reset fire cooldown
            self._last_fired_time = 0.0
            
            # Create and return a new projectile at tank's position
            return Projectile(self._x, self._y)
        
        return None

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            tuple[float, float]: The (x, y) position of the tank.
        """
        return (self._x, self._y)

    def get_health(self) -> int:
        """
        Get the current health of the tank.
        
        Returns:
            int: The health points of the tank.
        """
        return self._health

    def take_damage(self, damage: int) -> None:
        """
        Apply damage to the tank.
        
        Args:
            damage: The amount of damage to apply.
        """
        self._health -= damage
        if self._health < 0:
            self._health = 0