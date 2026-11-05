"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class with movement and interaction capabilities.
"""

class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default position and state.
        
        Sets up the projectile's initial position, velocity, and state attributes.
        """
        self.position_x: float = 0.0
        self.position_y: float = 0.0
        self.velocity_x: float = 0.0
        self.velocity_y: float = 0.0
        self.is_active: bool = False
    
    def move(self) -> None:
        """
        Move the projectile in the game world.
        
        Updates the projectile's position based on its velocity.
        """
        # Simple movement implementation - in a real game this would be more complex
        self.position_x += self.velocity_x
        self.position_y += self.velocity_y
    
    def interact(self) -> None:
        """
        Interact with the environment.
        
        Handles interactions such as hitting targets or boundaries.
        """
        # Simple interaction implementation - in a real game this would be more complex
        if self.is_active:
            # Example interaction: deactivate when reaching certain boundary
            if self.position_x > 100.0 or self.position_y > 100.0:
                self.is_active = False