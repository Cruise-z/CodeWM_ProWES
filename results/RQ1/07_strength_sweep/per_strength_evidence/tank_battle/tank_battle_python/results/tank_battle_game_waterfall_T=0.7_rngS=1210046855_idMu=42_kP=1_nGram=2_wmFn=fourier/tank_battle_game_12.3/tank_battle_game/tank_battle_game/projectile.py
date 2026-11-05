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
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: Initial X coordinate of the projectile
            y: Initial Y coordinate of the projectile
            direction: Direction of travel in degrees
            speed: Speed of the projectile
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = speed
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
        
        # Simple boundary check - deactivate if goes off-screen
        if self.x < 0 or self.x > 100 or self.y < 0 or self.y > 100:
            self.active = False
    
    def interact(self) -> Optional[Tank]:
        """
        Interact with environment elements.
        
        Checks if the projectile has hit anything (like a tank).
        In a more complex implementation, this might check against multiple targets.
        
        Returns:
            The tank that was hit, or None if no collision occurred
        """
        # For now, we'll just return None as this is a simplified version
        # In a real implementation, this would check against tanks or other obstacles
        return None
    
    def update(self) -> None:
        """
        Update the projectile's internal state.
        
        Handles any necessary updates like deactivation when out of bounds.
        """
        if not self.active:
            return
        
        # Move the projectile
        self.move()
        
        # Check if projectile is still active after moving
        if self.x < 0 or self.x > 100 or self.y < 0 or self.y > 100:
            self.active = False