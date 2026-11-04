"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction behaviors within the game.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 1.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is traveling in degrees
            speed: Speed of the projectile movement
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = speed
    
    def move(self, distance: Optional[float] = None) -> None:
        """
        Move the projectile forward in its current direction.
        
        Args:
            distance: Distance to move forward. If None, uses the projectile's speed.
        """
        # Use provided distance or default to speed
        move_distance = distance if distance is not None else self.speed
        
        # Simple movement logic - in a real implementation this would involve
        # trigonometric calculations based on direction
        self.x += move_distance * 0.1
        self.y += move_distance * 0.1
    
    def interact(self) -> bool:
        """
        Handle interaction with the environment.
        
        This could include things like hitting walls, targets, etc.
        
        Returns:
            True if interaction was successful, False otherwise
        """
        # In a more complex implementation, this might check for collisions
        # or other environmental interactions
        return True