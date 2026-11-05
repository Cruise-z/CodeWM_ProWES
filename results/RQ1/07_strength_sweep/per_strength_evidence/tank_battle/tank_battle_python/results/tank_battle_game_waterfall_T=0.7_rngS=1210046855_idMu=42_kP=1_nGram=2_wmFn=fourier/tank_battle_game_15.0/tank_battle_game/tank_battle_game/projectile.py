"""
Projectile entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction behavior.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with game elements.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, velocity_x: float = 0.0, 
                 velocity_y: float = 0.0, damage: int = 25) -> None:
        """
        Initialize a projectile with position, velocity, and damage properties.
        
        Args:
            x: Initial x-coordinate of the projectile
            y: Initial y-coordinate of the projectile
            velocity_x: Horizontal velocity of the projectile
            velocity_y: Vertical velocity of the projectile
            damage: Damage amount the projectile deals upon impact
        """
        self.x: float = x
        self.y: float = y
        self.velocity_x: float = velocity_x
        self.velocity_y: float = velocity_y
        self.damage: int = damage
        
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        Updates the projectile's position by adding its velocity components
        to the current position.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y
        
    def interact(self, target: Optional[Tank] = None) -> bool:
        """
        Handle interaction of the projectile with a target.
        
        Args:
            target: Optional target tank to interact with
            
        Returns:
            True if the projectile has interacted with something, False otherwise.
        """
        # For now, we'll just return True to indicate interaction occurred
        # In a more complex implementation, this might handle hitting targets,
        # boundaries, or other game elements
        return True