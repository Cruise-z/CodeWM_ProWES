"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction logic.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, x: float = 0.0, y: float = 0.0, velocity_x: float = 0.0, 
                 velocity_y: float = 0.0) -> None:
        """
        Initialize a projectile with position and velocity.
        
        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            velocity_x: X component of the projectile's velocity
            velocity_y: Y component of the projectile's velocity
        """
        self.x = x
        self.y = y
        self.velocity_x = velocity_x
        self.velocity_y = velocity_y
    
    def move(self, delta_time: float = 1.0) -> None:
        """
        Move the projectile based on its velocity.
        
        Args:
            delta_time: Time interval for the movement calculation
        """
        # Update position based on velocity and time
        self.x += self.velocity_x * delta_time
        self.y += self.velocity_y * delta_time
    
    def interact(self) -> Optional[bool]:
        """
        Handle interaction of the projectile with the environment.
        
        This could include hitting targets, terrain, etc.
        
        Returns:
            True if interaction was successful, None otherwise
        """
        # In a more complex implementation, this would check for collisions
        # with targets or obstacles and handle the appropriate responses
        print("Projectile interacted with environment!")
        return True