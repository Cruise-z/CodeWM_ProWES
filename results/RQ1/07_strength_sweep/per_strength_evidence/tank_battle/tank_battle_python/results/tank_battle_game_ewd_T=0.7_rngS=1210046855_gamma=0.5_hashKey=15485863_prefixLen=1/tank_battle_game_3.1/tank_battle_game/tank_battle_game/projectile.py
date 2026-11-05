"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction behaviors within the game.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float, y: float) -> None:
        """
        Initialize a new projectile instance.
        
        Args:
            x (float): Initial x-coordinate of the projectile.
            y (float): Initial y-coordinate of the projectile.
        """
        self._x: float = x
        self._y: float = y
        self._speed: float = 5.0
        self._active: bool = True
        
    def move(self) -> None:
        """
        Move the projectile in the game world.
        
        This method updates the projectile's position based on its speed
        and direction. In a real implementation this would include more complex
        physics or trajectory calculations.
        """
        # Example movement logic - moving upward (positive y direction)
        self._y += self._speed
        
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game environment.
        
        This could include hitting targets, terrain, or other game objects.
        For now, we simply check if the projectile is out of bounds.
        """
        # Simple boundary check - deactivate if projectile goes off screen
        if self._y > 100.0:  # Assuming 100.0 is the upper boundary
            self._active = False
            
    def is_active(self) -> bool:
        """
        Check if the projectile is still active in the game.
        
        Returns:
            bool: True if the projectile is active, False otherwise.
        """
        return self._active
        
    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            tuple[float, float]: A tuple containing the x and y coordinates.
        """
        return (self._x, self._y)
        
    def get_damage(self) -> int:
        """
        Get the damage dealt by this projectile.
        
        Returns:
            int: The damage amount.
        """
        return 25
        
    def handle_collision(self, tank: Tank) -> bool:
        """
        Handle collision with a tank.
        
        Args:
            tank (Tank): The tank that was hit.
            
        Returns:
            bool: True if collision was handled, False otherwise.
        """
        # Reduce tank health
        tank._health -= self.get_damage()  # Accessing protected member for simplicity
        # Deactivate projectile
        self._active = False
        return True