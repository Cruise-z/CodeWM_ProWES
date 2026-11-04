"""
Projectile entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank."""

    def __init__(self, x: float, y: float) -> None:
        """
        Initialize the projectile with starting position.
        
        Args:
            x (float): Initial x coordinate of the projectile.
            y (float): Initial y coordinate of the projectile.
        """
        self.x: float = x
        self.y: float = y
        self.speed: float = 5.0

    def move(self) -> None:
        """
        Move the projectile forward.
        
        Updates the projectile's position based on its speed in the x direction.
        """
        self.x += self.speed

    def interact(self) -> Optional[str]:
        """
        Handle projectile interaction with environment or targets.
        
        In this basic implementation, the projectile simply disappears after moving
        a certain distance. In a more complex game, this could check for hits
        against tanks or obstacles.
        
        Returns:
            Optional[str]: A string describing the interaction result, or None if no interaction.
        """
        # Simple interaction: projectile disappears after traveling far enough
        if self.x > 100.0:
            return "disappeared"
        return None