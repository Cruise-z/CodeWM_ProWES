"""
Projectile entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional
from tank_battle_game.collision import Collision


class Projectile:
    """
    Represents a projectile entity in the battle game.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with game elements.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, velocity_x: float = 1.0, 
                 velocity_y: float = 0.0, damage: int = 25) -> None:
        """
        Initialize a projectile with position, velocity, and damage properties.
        
        Args:
            x: Initial x-coordinate of the projectile
            y: Initial y-coordinate of the projectile
            velocity_x: Horizontal velocity of the projectile
            velocity_y: Vertical velocity of the projectile
            damage: Damage amount the projectile deals on impact
        """
        self.x: float = x
        self.y: float = y
        self.velocity_x: float = velocity_x
        self.velocity_y: float = velocity_y
        self.damage: int = damage
        self.active: bool = True
    
    def move(self) -> None:
        """
        Update the projectile's position based on its velocity.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y
    
    def interact(self) -> None:
        """
        Handle interactions between the projectile and the game environment.
        
        This method could be extended to handle boundary checks,
        terrain interactions, etc.
        """
        # Example interaction: check if projectile is out of bounds
        # For now we'll just mark as inactive if it goes off-screen
        if self.x < 0 or self.x > 1000 or self.y < 0 or self.y > 1000:
            self.active = False