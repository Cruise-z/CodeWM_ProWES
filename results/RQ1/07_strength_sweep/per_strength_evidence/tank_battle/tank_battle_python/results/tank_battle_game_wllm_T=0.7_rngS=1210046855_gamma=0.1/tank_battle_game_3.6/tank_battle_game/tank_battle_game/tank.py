"""
Tank domain entity module for the tank battle game.

This module implements the tank entity with movement and firing capabilities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self) -> None:
        """Initialize the tank with default position and state."""
        self.x: float = 0.0
        self.y: float = 0.0
        self.angle: float = 0.0
        self.can_fire_flag: bool = True
    
    def move(self) -> None:
        """
        Move the tank in the game world.
        
        This method updates the tank's position based on its current state.
        """
        # In a real implementation, this would contain movement logic
        # For now, we'll just simulate a move
        self.x += 1.0
        self.y += 1.0
    
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self.can_fire_flag
    
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile if fired, None otherwise.
        """
        if self.can_fire():
            # Reset fire flag to prevent continuous firing
            self.can_fire_flag = False
            
            # Create and return a new projectile at the tank's position
            return Projectile(self.x, self.y)
        
        return None