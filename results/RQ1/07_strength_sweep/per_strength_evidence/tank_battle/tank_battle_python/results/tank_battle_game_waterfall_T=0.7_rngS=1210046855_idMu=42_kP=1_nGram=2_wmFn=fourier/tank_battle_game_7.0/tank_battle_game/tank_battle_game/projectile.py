"""
Projectile entity module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Optional
from tank_battle_game.collision import Collision


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class handles projectile movement, interaction with environment,
    and position tracking.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, velocity_x: float = 1.0, 
                 velocity_y: float = 0.0, damage: int = 25) -> None:
        """
        Initialize a projectile with default or specified properties.
        
        Args:
            x (float): Initial X coordinate of the projectile. Defaults to 0.0.
            y (float): Initial Y coordinate of the projectile. Defaults to 0.0.
            velocity_x (float): Horizontal velocity of the projectile. Defaults to 1.0.
            velocity_y (float): Vertical velocity of the projectile. Defaults to 0.0.
            damage (int): Damage dealt by this projectile. Defaults to 25.
        """
        self.x: float = x
        self.y: float = y
        self.velocity_x: float = velocity_x
        self.velocity_y: float = velocity_y
        self.damage: int = damage
        self._active: bool = True
    
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        Updates the projectile's position by adding its velocity components
        to the current coordinates.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with the environment.
        
        This method can be extended to handle various interactions like
        hitting walls, obstacles, or other game elements.
        """
        # For now, we simply check if the projectile is out of bounds
        # In a more complex implementation, this could check for collisions
        # with static objects, terrain, etc.
        pass
    
    def is_active(self) -> bool:
        """
        Check if the projectile is still active (not destroyed).
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._active
    
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        
        Marks the projectile as inactive, typically after it has hit something
        or gone out of bounds.
        """
        self._active = False