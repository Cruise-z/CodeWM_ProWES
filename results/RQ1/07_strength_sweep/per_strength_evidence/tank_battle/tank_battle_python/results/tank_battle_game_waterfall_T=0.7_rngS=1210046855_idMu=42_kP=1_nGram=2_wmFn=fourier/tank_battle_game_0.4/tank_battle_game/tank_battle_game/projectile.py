"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction behaviors.
"""

class Projectile:
    """Represents a projectile in the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the projectile with default properties.
        
        Sets up the projectile's position, velocity, and other attributes.
        """
        self.position_x: float = 0.0
        self.position_y: float = 0.0
        self.velocity_x: float = 0.0
        self.velocity_y: float = 0.0
        self.active: bool = False
    
    def move(self) -> None:
        """
        Move the projectile based on its velocity.
        
        Updates the projectile's position according to its current velocity.
        """
        self.position_x += self.velocity_x
        self.position_y += self.velocity_y
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with the environment.
        
        This method would typically handle things like terrain interaction,
        destruction of targets, or other environmental effects.
        """
        # In a real implementation, this would contain logic for projectile interactions
        if self.active:
            # Simple interaction logic - decrease velocity over time
            self.velocity_x *= 0.99
            self.velocity_y *= 0.99
            
            # If velocity becomes very small, deactivate the projectile
            if abs(self.velocity_x) < 0.01 and abs(self.velocity_y) < 0.01:
                self.active = False