"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial (vx, vy) velocity components of the projectile.
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its velocity.
        """
        # Update position based on velocity
        new_x = self._position[0] + self._velocity[0]
        new_y = self._position[1] + self._velocity[1]
        self._position = (new_x, new_y)
        
        # In a more complex implementation, this would involve physics calculations
        # For now, we'll just print a message to indicate the action
        print("Projectile moving")
    
    def interact(self) -> None:
        """Handle interactions of the projectile with other game elements.
        
        This method would typically check for collisions or other effects
        when the projectile interacts with environment elements or other entities.
        """
        # In a more complex implementation, this would involve collision checking
        # or triggering effects when the projectile hits something
        # For now, we'll just print a message to indicate the action
        print("Projectile interacting with environment")