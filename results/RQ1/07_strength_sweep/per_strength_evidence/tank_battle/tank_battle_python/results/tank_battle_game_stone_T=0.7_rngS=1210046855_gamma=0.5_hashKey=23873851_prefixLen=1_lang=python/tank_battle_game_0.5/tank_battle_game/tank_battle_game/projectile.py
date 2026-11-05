"""
Projectile domain entity module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction functionality within the game.
"""

from typing import Tuple


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""
    
    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile
            velocity: The initial (vx, vy) velocity components of the projectile
        """
        self._position = position
        self._velocity = velocity
    
    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its velocity,
        simulating motion through the game world.
        """
        # Update position based on velocity
        new_x = self._position[0] + self._velocity[0]
        new_y = self._position[1] + self._velocity[1]
        self._position = (new_x, new_y)
        
        print("Projectile moving")
    
    def interact(self) -> None:
        """
        Handle interaction of the projectile with the game environment.
        
        This method would typically check for collisions with obstacles,
        targets, or other game elements, but for this simplified implementation
        we'll just print a message indicating interaction.
        """
        print("Projectile interacting with environment")
    
    @property
    def position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The (x, y) coordinates of the projectile
        """
        return self._position
    
    @property
    def velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            The (vx, vy) velocity components of the projectile
        """
        return self._velocity