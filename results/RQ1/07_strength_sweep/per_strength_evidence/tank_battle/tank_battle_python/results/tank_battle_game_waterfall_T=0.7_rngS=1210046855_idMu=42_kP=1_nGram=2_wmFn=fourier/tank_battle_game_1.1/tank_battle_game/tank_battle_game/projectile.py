"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple, Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 10.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x (float): Initial x coordinate of the projectile
            y (float): Initial y coordinate of the projectile
            direction (float): Initial direction of the projectile in degrees
            speed (float): Speed of the projectile
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = speed
        self.active = False
    
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        """
        import math
        rad = math.radians(self.direction)
        self.x += self.speed * math.cos(rad)
        self.y += self.speed * math.sin(rad)
    
    def interact(self, tank: Tank) -> bool:
        """
        Handle interaction with a tank.
        
        Args:
            tank (Tank): The tank to interact with
            
        Returns:
            bool: True if the projectile hit the tank, False otherwise
        """
        # Simple distance-based collision detection
        import math
        distance = math.sqrt((self.x - tank.x)**2 + (self.y - tank.y)**2)
        # Assume tank radius is 20 units for collision detection
        if distance < 20.0:
            return True
        return False
    
    def activate(self, x: float, y: float, direction: float) -> None:
        """
        Activate the projectile at the given position and direction.
        
        Args:
            x (float): X coordinate to activate at
            y (float): Y coordinate to activate at
            direction (float): Direction to move in
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.active = True
    
    def deactivate(self) -> None:
        """
        Deactivate the projectile.
        """
        self.active = False
    
    def update(self) -> None:
        """
        Update the projectile's state.
        
        This method should be called every frame to handle movement and state changes.
        """
        if self.active:
            self.move()