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
        
        Sets up the tank's initial position and firing readiness.
        """
        self.x: float = 0.0
        self.y: float = 0.0
        self.is_firing_ready: bool = True

    def move(self) -> None:
        """
        Move the tank to a new position.
        
        In this basic implementation, the tank moves to a fixed position.
        In a more complex game, this would involve input handling and physics.
        """
        # Example movement logic - moving to a fixed position
        self.x += 1.0
        self.y += 1.0

    def can_fire(self) -> bool:
        """
        Check if the tank is ready to fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self.is_firing_ready

    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile instance if fired, None otherwise.
        """
        if self.can_fire():
            # Reset firing readiness
            self.is_firing_ready = False
            
            # Create and return a new projectile at the tank's position
            return Projectile(self.x, self.y)
        
        return None