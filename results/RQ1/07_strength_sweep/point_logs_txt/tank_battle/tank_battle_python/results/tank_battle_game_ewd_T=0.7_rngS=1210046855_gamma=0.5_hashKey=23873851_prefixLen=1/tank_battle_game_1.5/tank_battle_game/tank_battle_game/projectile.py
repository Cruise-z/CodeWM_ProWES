"""
Projectile entity module for the tank battle game.

This module defines the Projectile class which handles projectile movement and interaction logic.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game."""

    def __init__(self, x: float = 0.0, y: float = 0.0, velocity_x: float = 0.0, velocity_y: float = 0.0) -> None:
        """
        Initialize a projectile with optional starting position and velocity.
        
        Args:
            x: Initial x-coordinate of the projectile (default: 0.0)
            y: Initial y-coordinate of the projectile (default: 0.0)
            velocity_x: Initial velocity in x-direction (default: 0.0)
            velocity_y: Initial velocity in y-direction (default: 0.0)
        """
        self._x = x
        self._y = y
        self._velocity_x = velocity_x
        self._velocity_y = velocity_y

    def move(self) -> None:
        """
        Move the projectile based on its current velocity.
        """
        self._x += self._velocity_x
        self._y += self._velocity_y

    def interact(self) -> Optional[str]:
        """
        Handle interactions of the projectile with the environment.
        
        Returns:
            str: A message indicating the interaction result,
                 or None if no interaction occurred.
        """
        # In a more complex implementation, this might check boundaries,
        # interact with obstacles, or trigger effects
        # For now, we'll just return a simple message
        return "Projectile interacted with environment"