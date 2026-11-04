"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction behaviors.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, direction: float = 0.0, speed: float = 5.0) -> None:
        """
        Initialize a projectile with position, direction, and speed.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            direction: Direction the projectile is moving in degrees
            speed: Speed of the projectile movement
        """
        self.x = x
        self.y = y
        self.direction = direction
        self.speed = speed
    
    def move(self, distance: float = 1.0) -> None:
        """
        Move the projectile forward in its current direction.
        
        Args:
            distance: Distance to move forward
        """
        # In a real implementation, this would update position based on direction and speed
        # For now, we'll just print a message to indicate movement
        print(f"Projectile moved forward by {distance} units")
    
    def interact(self) -> Optional[str]:
        """
        Interact with the environment (e.g., hit walls, targets).
        
        Returns:
            A string describing the interaction result, or None if no interaction occurred
        """
        # In a real implementation, this would handle interactions with environment
        # For now, we'll just print a message to indicate interaction
        print("Projectile interacted with environment")
        return "Interaction completed"