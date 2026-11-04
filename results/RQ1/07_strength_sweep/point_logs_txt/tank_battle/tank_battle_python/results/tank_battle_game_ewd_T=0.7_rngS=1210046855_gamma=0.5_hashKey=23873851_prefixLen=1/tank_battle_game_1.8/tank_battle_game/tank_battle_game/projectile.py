"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional, Tuple


class Projectile:
    """Represents a projectile in the battle game."""

    def __init__(self, position: Tuple[float, float] = (0.0, 0.0), velocity: Tuple[float, float] = (0.0, 0.0)) -> None:
        """
        Initialize the projectile with a position and velocity.
        
        Args:
            position: Tuple representing the projectile's x and y coordinates.
            velocity: Tuple representing the projectile's velocity in x and y directions.
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        
        This method updates the projectile's position according to its velocity.
        """
        # In a real implementation, this would calculate new position
        # based on velocity and time, but for now we'll just print a message
        print("Projectile moved")

    def interact(self) -> Optional[bool]:
        """
        Interact with the environment or other game objects.
        
        Returns:
            bool: True if interaction was successful, None otherwise.
        """
        # In a real implementation, this would handle interactions
        # such as hitting targets or boundaries
        print("Projectile interacted with environment")
        return True