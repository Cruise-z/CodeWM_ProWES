"""
Tank entity module for the tank battle game.

This module defines the Tank class responsible for tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self._x: float = 0.0
        self._y: float = 0.0
        self._health: int = 100
        self._firing_cooldown: int = 0

    def move(self) -> None:
        """
        Handle tank movement logic.
        
        This method would typically update the tank's position based on input,
        but for this simplified implementation, we'll just print a message.
        """
        print("Tank moved")

    def should_fire(self) -> bool:
        """
        Determine if the tank should fire a projectile.
        
        Returns:
            bool: True if tank can fire, False otherwise.
        """
        if self._firing_cooldown <= 0:
            self._firing_cooldown = 30  # Set cooldown period
            return True
        return False

    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Projectile: A new projectile instance, or None if cannot fire.
        """
        if self.should_fire():
            projectile = Projectile(self._x, self._y)
            return projectile
        return None

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the tank.
        
        Returns:
            tuple[float, float]: The x and y coordinates of the tank.
        """
        return (self._x, self._y)

    def take_damage(self, damage: int) -> None:
        """
        Apply damage to the tank.
        
        Args:
            damage: The amount of damage to apply.
        """
        self._health -= damage
        if self._health < 0:
            self._health = 0

    def is_alive(self) -> bool:
        """
        Check if the tank is still alive.
        
        Returns:
            bool: True if tank has health greater than 0, False otherwise.
        """
        return self._health > 0

    def update(self) -> None:
        """
        Update tank state, including cooldowns.
        """
        if self._firing_cooldown > 0:
            self._firing_cooldown -= 1