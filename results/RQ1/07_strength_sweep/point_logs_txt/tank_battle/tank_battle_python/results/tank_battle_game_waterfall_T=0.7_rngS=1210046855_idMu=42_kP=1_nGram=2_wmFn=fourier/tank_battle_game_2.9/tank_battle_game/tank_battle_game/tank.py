"""
Tank entity module for the tank battle game.

This module implements the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""

    def __init__(self) -> None:
        """
        Initialize the tank with default position and state.
        
        Sets up the tank's initial position at (0, 0) and sets fire cooldown to 0.
        """
        self.x: float = 0.0
        self.y: float = 0.0
        self.fire_cooldown: int = 0

    def move(self) -> None:
        """
        Move the tank based on its current state.
        
        In this basic implementation, the tank moves forward by 1 unit in x direction.
        In a more complex game, this would include handling input and physics.
        """
        self.x += 1.0

    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank is ready to fire (cooldown expired), False otherwise.
        """
        return self.fire_cooldown <= 0

    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Creates and returns a new projectile at the tank's current position.
        Sets up fire cooldown to prevent rapid firing.
        
        Returns:
            Optional[Projectile]: A new projectile instance or None if cannot fire.
        """
        if not self.can_fire():
            return None
            
        # Reset cooldown
        self.fire_cooldown = 10
        
        # Create projectile at tank's position
        projectile = Projectile(self.x, self.y)
        return projectile