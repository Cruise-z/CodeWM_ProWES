"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile
movement and interaction behaviors within the game.
"""

from typing import Optional
from tank_battle_game.tank import Tank


class Projectile:
    """Represents a projectile fired from a tank in the battle game."""
    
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
        and direction. In a real implementation, this might include
        physics calculations or trajectory tracking.
        """
        # Simple forward movement - in a real game this would be more complex
        self._x += self._speed
        
    def interact(self) -> None:
        """
        Handle interactions between the projectile and the game environment.
        
        This could include hitting targets, terrain, or other game objects.
        For now, we simply mark the projectile as inactive after interacting.
        """
        # Example interaction - in a real implementation this would be more complex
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
        # Example collision handling - reduce tank health
        # In a real implementation, this would be more sophisticated
        return True