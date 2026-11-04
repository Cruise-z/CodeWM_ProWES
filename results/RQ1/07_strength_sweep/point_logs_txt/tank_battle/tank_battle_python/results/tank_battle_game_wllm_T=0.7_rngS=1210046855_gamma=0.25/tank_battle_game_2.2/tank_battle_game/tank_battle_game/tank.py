"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0) -> None:
        """Initialize the tank with position.
        
        Args:
            x: Initial x coordinate of the tank
            y: Initial y coordinate of the tank
        """
        self.x: float = x
        self.y: float = y
        self._can_fire_flag: bool = True
    
    def move(self) -> None:
        """Move the tank in the game world.
        
        This method updates the tank's position based on its movement logic.
        """
        # Simple movement logic - in a real game this would be more complex
        self.x += 1.0
        self.y += 1.0
    
    def can_fire(self) -> bool:
        """Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise
        """
        return self._can_fire_flag
    
    def fire(self) -> Optional[Projectile]:
        """Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: The fired projectile or None if cannot fire
        """
        if not self.can_fire():
            return None
            
        # Create a new projectile at the tank's position
        projectile = Projectile(self.x, self.y)
        
        # Reset fire flag (in a real game, this might be on a cooldown)
        self._can_fire_flag = False
        
        return projectile