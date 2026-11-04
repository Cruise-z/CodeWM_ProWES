"""
Tank entity module for the tank battle game.

This module defines the Tank class which handles tank movement and firing logic.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self) -> None:
        """Initialize the tank with default properties."""
        self.x: float = 0.0
        self.y: float = 0.0
        self.direction: float = 0.0
        self.health: int = 100
        self.ammo: int = 10
    
    def move(self) -> None:
        """Move the tank forward based on its direction.
        
        This method updates the tank's position based on its current direction.
        """
        # Simple movement logic - in a real game this would be more complex
        self.x += 1.0 * self.direction
        self.y += 1.0 * self.direction
    
    def can_fire(self) -> bool:
        """Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank has ammo, False otherwise.
        """
        return self.ammo > 0
    
    def fire(self) -> Optional[Projectile]:
        """Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile if firing is successful,
            None otherwise.
        """
        if self.can_fire():
            self.ammo -= 1
            # Create projectile at tank's position and direction
            return Projectile(self.x, self.y, self.direction)
        return None