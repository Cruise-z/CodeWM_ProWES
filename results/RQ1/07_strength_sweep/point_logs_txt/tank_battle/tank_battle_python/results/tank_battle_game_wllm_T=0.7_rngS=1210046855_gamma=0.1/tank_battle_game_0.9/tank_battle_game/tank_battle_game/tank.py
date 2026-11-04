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
        # For now, we'll just print a message to indicate movement
        print("Tank moving...")

    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        # In a real implementation, this would check cooldown and other conditions
        return True

    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile if fired, None otherwise.
        """
        # Create and return a new projectile at the tank's position
        projectile = Projectile(self._x, self._y)
        return projectile