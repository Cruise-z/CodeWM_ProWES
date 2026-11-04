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
        # Update position based on velocity
        self._position = (
            self._position[0] + self._velocity[0],
            self._position[1] + self._velocity[1]
        )
        print(f"Projectile moved to position {self._position}")

    def interact(self) -> Optional[bool]:
        """
        Handle interaction of the projectile with the environment.
        
        Returns:
            bool: True if interaction was processed successfully, None otherwise.
        """
        # In a real implementation, this would handle interactions like 
        # hitting walls, tanks, or other obstacles
        print("Projectile interacted with environment")
        return True