"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile movement and interaction behaviors
as specified in the game design.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple
            velocity: Initial velocity of the projectile as (vx, vy) tuple
        """
        self.position = position
        self.velocity = velocity
    
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        This method updates the projectile's position based on its velocity
        in each game tick.
        """
        # In a real implementation, this would update position based on velocity
        # For now, we'll just print a message indicating movement
        print("Projectile moved")
    
    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game environment.
        
        This method defines what happens when the projectile interacts
        with other game objects or elements in the environment.
        """
        # In a real implementation, this would handle collisions, terrain effects, etc.
        # For now, we'll just print a message indicating interaction
        print("Projectile interacted with environment")