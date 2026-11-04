"""
Projectile movement and interaction module for the tank battle game.

This module implements the projectile entity with movement and interaction capabilities.
"""

from typing import Tuple


class Projectile:
    """
    Projectile entity class representing a bullet fired from a tank.
    
    This class encapsulates the behavior of a projectile including movement
    and interaction with game elements.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), 
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a given position and velocity.
        
        Args:
            position: Initial position of the projectile as (x, y) tuple.
                      Defaults to (0.0, 0.0).
            velocity: Initial velocity of the projectile as (vx, vy) tuple.
                      Defaults to (0.0, 0.0).
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its velocity
        in each time step.
        """
        # Update position based on velocity
        new_x = self._position[0] + self._velocity[0]
        new_y = self._position[1] + self._velocity[1]
        self._position = (new_x, new_y)
        
        # In a real implementation, this would include more complex physics
        # such as gravity, friction, etc., but for now we'll just print a message
        print(f"Projectile moved to position {self._position}")

    def interact(self) -> None:
        """
        Handle interactions between the projectile and game environment.
        
        This method represents the projectile's behavior when interacting
        with other game elements such as tanks, walls, or terrain.
        """
        # In a real implementation, this would check for collisions with
        # other objects and handle appropriate responses
        # For now, we'll just print a message
        print("Projectile interacted with environment")