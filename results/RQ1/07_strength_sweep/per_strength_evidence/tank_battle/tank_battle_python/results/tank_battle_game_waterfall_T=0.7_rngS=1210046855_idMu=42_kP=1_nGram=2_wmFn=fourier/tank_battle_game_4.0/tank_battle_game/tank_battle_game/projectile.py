"""
Projectile entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class encapsulates the behavior of a projectile including movement and interaction capabilities.
    """
    
    def __init__(self, x: float, y: float, direction: float) -> None:
        """
        Initialize the projectile with position and direction.
        
        Args:
            x (float): Initial x coordinate of the projectile.
            y (float): Initial y coordinate of the projectile.
            direction (float): Direction of the projectile movement.
        """
        self.x: float = x
        self.y: float = y
        self.direction: float = direction
        self.speed: float = 2.0
    
    def move(self) -> None:
        """
        Move the projectile based on its current direction and speed.
        
        This method updates the projectile's position based on its direction and speed.
        """
        # Move the projectile forward in its current direction
        self.x += self.speed * self.direction
        self.y += self.speed * self.direction
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with game elements.
        
        In a real implementation, this might handle interactions with tanks, walls, etc.
        For now, it's a placeholder for potential future functionality.
        """
        # Placeholder for interaction logic
        pass
    
    def is_off_screen(self, screen_width: int, screen_height: int) -> bool:
        """
        Check if the projectile is off-screen.
        
        Args:
            screen_width (int): Width of the game screen.
            screen_height (int): Height of the game screen.
            
        Returns:
            bool: True if the projectile is off-screen, False otherwise.
        """
        return (self.x < 0 or self.x > screen_width or 
                self.y < 0 or self.y > screen_height)
    
    def collides_with_tank(self, tank: Tank) -> bool:
        """
        Check if the projectile collides with a tank.
        
        Args:
            tank (Tank): The tank to check collision against.
            
        Returns:
            bool: True if collision occurs, False otherwise.
        """
        # Simple distance-based collision detection
        distance_squared = (self.x - tank.x) ** 2 + (self.y - tank.y) ** 2
        # Assume tank radius is 1.0 for collision calculation
        return distance_squared <= 1.0