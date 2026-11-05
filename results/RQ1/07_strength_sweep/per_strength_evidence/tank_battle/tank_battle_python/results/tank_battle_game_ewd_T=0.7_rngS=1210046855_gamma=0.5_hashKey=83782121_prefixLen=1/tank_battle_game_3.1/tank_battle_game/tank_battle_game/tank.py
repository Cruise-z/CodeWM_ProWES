"""
Tank domain entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a tank with position and direction.
        
        Args:
            x: X coordinate of the tank's position
            y: Y coordinate of the tank's position
            direction: Direction the tank is facing in degrees
        """
        self._x = x
        self._y = y
        self._direction = direction
        self._can_fire_flag = True

    def move(self) -> None:
        """
        Move the tank forward based on its current direction.
        
        This method updates the tank's position according to its direction
        and movement speed. Implementation details are left to the specific
        game mechanics.
        """
        # In a more complex implementation, this would move the tank
        # based on its current direction and speed
        pass

    def fire(self) -> Projectile:
        """
        Fire a projectile from the tank.
        
        Returns:
            A new Projectile instance representing the fired projectile
        """
        # Create a new projectile at the tank's position and direction
        projectile = Projectile(
            x=self._x,
            y=self._y,
            direction=self._direction
        )
        # Reset firing capability after firing
        self._can_fire_flag = False
        return projectile

    def can_fire(self) -> bool:
        """
        Check if the tank can currently fire.
        
        Returns:
            True if the tank can fire, False otherwise
        """
        return self._can_fire_flag

    def reload(self) -> None:
        """
        Reload the tank's weapon.
        
        Makes the tank able to fire again.
        """
        self._can_fire_flag = True

    @property
    def x(self) -> float:
        """Get the tank's X coordinate."""
        return self._x

    @property
    def y(self) -> float:
        """Get the tank's Y coordinate."""
        return self._y

    @property
    def direction(self) -> float:
        """Get the tank's direction in degrees."""
        return self._direction