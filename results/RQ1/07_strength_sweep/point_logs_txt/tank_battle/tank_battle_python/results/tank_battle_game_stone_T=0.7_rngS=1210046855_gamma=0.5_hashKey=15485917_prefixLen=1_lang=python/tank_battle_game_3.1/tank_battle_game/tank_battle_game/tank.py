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
        self._can_fire_flag: bool = True

    def move(self) -> None:
        """
        Move the tank.

        This method updates the tank's position.
        In a more complex implementation, this would handle actual movement logic.
        """
        # Placeholder for movement logic
        # For now, we just simulate movement
        self._x += 1.0
        self._y += 1.0

    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.

        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self._can_fire_flag

    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.

        Returns:
            Optional[Projectile]: A new projectile instance if fired, None otherwise.
        """
        if not self.can_fire():
            return None
            
        # Create a new projectile at the tank's position
        projectile = Projectile(self._x, self._y)
        
        # Reset firing flag after firing
        self._can_fire_flag = False
        
        return projectile