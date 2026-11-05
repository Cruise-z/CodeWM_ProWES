"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Tuple


class Projectile:
    """
    Represents a projectile in the battle game.
    
    This class encapsulates the behavior of a projectile including movement and interaction.
    """

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0),
                 velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
        Args:
            position: The initial (x, y) coordinates of the projectile.
            velocity: The initial (vx, vy) velocity components of the projectile.
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Update the projectile's position based on its velocity.
        
        This method advances the projectile's position by adding its velocity
        components to its current coordinates.
        """
        # Update position based on velocity
        x, y = self._position
        vx, vy = self._velocity
        self._position = (x + vx, y + vy)

    def interact(self) -> None:
        """
        Handle interactions of the projectile with the game environment.
        
        This method would typically handle collisions with objects, terrain,
        or other game elements.
        """
        # In a real implementation, this would handle interactions
        # such as hitting targets or boundaries
        pass

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the projectile.
        
        Returns:
            The (x, y) coordinates of the projectile.
        """
        return self._position

    def set_position(self, position: Tuple[float, float]) -> None:
        """
        Set the position of the projectile.
        
        Args:
            position: The new (x, y) coordinates for the projectile.
        """
        self._position = position

    def get_velocity(self) -> Tuple[float, float]:
        """
        Get the current velocity of the projectile.
        
        Returns:
            The (vx, vy) velocity components of the projectile.
        """
        return self._velocity

    def set_velocity(self, velocity: Tuple[float, float]) -> None:
        """
        Set the velocity of the projectile.
        
        Args:
            velocity: The new (vx, vy) velocity components for the projectile.
        """
        self._velocity = velocity