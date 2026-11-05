"""
Projectile entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction behavior in the game.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with game elements.
    """
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0) -> None:
        """
        Initialize a projectile with position and direction.
        
        Args:
            x: Initial X coordinate of the projectile
            y: Initial Y coordinate of the projectile
            direction: Initial direction of the projectile in degrees
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = 2.0
        self.active = True
    
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        Updates the projectile's position according to its current direction
        and speed. This is a simplified movement implementation.
        """
        # Move in the current direction
        self.x += self.speed * 0.1
        self.y += self.speed * 0.1
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with environment.
        
        This method could check for collisions with tanks, walls, etc.
        For now, it simply marks the projectile as inactive when it moves too far.
        """
        # Simple boundary check - deactivate if too far from origin
        if abs(self.x) > 100.0 or abs(self.y) > 100.0:
            self.active = False
    
    def hit_target(self, target: Tank) -> bool:
        """
        Check if the projectile hits a target tank.
        
        Args:
            target: The tank to check for collision
            
        Returns:
            True if the projectile collides with the target tank, False otherwise
        """
        # Simple distance-based collision check
        distance_squared = (self.x - target.x) ** 2 + (self.y - target.y) ** 2
        return distance_squared < 1.0  # Assume tank radius is 1.0
    
    def update(self) -> None:
        """
        Update the projectile's internal state.
        
        Handles any necessary state updates such as position or active status.
        """
        if self.active:
            self.move()
            self.interact()