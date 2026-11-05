"""
Tank domain entity module for the tank battle game.

This module implements the Tank class with movement and firing capabilities.
"""

from typing import Optional
from tank_battle_game.projectile import Projectile


class Tank:
    """Represents a tank in the battle game with movement and firing capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0) -> None:
        """
        Initialize a tank with optional starting position.
        
        Args:
            x (float): Initial x-coordinate of the tank. Defaults to 0.0.
            y (float): Initial y-coordinate of the tank. Defaults to 0.0.
        """
        self.x: float = x
        self.y: float = y
        self.speed: float = 5.0
        self.fire_cooldown: int = 0
        
    def move(self, direction: str = "forward") -> None:
        """
        Move the tank in the specified direction.
        
        Args:
            direction (str): Direction to move the tank. 
                           Valid values: "forward", "backward", "left", "right".
                           Defaults to "forward".
        """
        if direction == "forward":
            self.y += self.speed
        elif direction == "backward":
            self.y -= self.speed
        elif direction == "left":
            self.x -= self.speed
        elif direction == "right":
            self.x += self.speed
            
    def can_fire(self) -> bool:
        """
        Check if the tank can fire a projectile.
        
        Returns:
            bool: True if the tank can fire, False otherwise.
        """
        return self.fire_cooldown <= 0
        
    def fire(self) -> Optional[Projectile]:
        """
        Fire a projectile from the tank.
        
        Returns:
            Optional[Projectile]: A new projectile if fired, None otherwise.
        """
        if self.can_fire():
            # Create a projectile at the tank's position
            projectile = Projectile(self.x, self.y)
            
            # Reset fire cooldown
            self.fire_cooldown = 10
            
            return projectile
            
        return None
        
    def update(self) -> None:
        """
        Update the tank's internal state.
        
        This method handles any periodic updates like cooldown reduction.
        """
        if self.fire_cooldown > 0:
            self.fire_cooldown -= 1