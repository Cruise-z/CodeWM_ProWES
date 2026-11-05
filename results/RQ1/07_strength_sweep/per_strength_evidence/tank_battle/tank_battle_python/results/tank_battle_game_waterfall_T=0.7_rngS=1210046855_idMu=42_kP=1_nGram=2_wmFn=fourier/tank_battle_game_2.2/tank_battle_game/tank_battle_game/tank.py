"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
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
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = 5.0
        self.fire_cooldown = 0

    def move(self) -> None:
        """
        Move the tank based on its current direction and speed.
        
        Updates the tank's position according to its movement parameters.
        """
        # Simple movement logic - moving forward in current direction
        self.x += self.speed * 0.1  # Example movement calculation
        self.y += self.speed * 0.1

    def should_fire(self) -> bool:
        """
        Determine if the tank should fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise
        """
        # Basic firing logic - tank fires every 10 cycles
        if self.fire_cooldown <= 0:
            self.fire_cooldown = 10
            return True
        else:
            self.fire_cooldown -= 1
            return False

    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Projectile: A new projectile instance or None if firing is not possible
        """
        if self.should_fire():
            # Create a new projectile at the tank's position
            # with the same direction as the tank
            return Projectile(
                x=self.x,
                y=self.y,
                direction=self.direction,
                speed=10.0
            )
        return None