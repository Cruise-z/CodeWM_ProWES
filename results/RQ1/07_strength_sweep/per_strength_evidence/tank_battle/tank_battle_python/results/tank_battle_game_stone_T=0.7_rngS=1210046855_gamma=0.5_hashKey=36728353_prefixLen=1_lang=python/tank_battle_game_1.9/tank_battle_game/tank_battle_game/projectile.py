"""
Projectile movement and interaction module for the tank battle game.

This module implements the Projectile class which handles projectile movement
and interaction with the game environment.
"""

from typing import Optional


class Projectile:
    """Represents a projectile in the battle game with movement and interaction capabilities."""

    def __init__(self, x: float = 0.0, y: float = 0.0, velocity_x: float = 0.0, velocity_y: float = 0.0) -> None:
        """
        Initialize a projectile with position and velocity.

        Args:
            x: X coordinate of the projectile's position
            y: Y coordinate of the projectile's position
            velocity_x: X component of the projectile's velocity
            velocity_y: Y component of the projectile's velocity
        """
        self._x = x
        self._y = y
        self._velocity_x = velocity_x
        self._velocity_y = velocity_y

    def move(self, time_step: float = 1.0) -> None:
        """
        Move the projectile based on its velocity.

        Args:
            time_step: Time increment for the movement calculation (default: 1.0)
        """
        # Update position based on velocity and time step
        self._x += self._velocity_x * time_step
        self._y += self._velocity_y * time_step
        
        # In a real implementation, this would include physics calculations
        # For now, we'll just print a message to indicate movement
        print(f"Projectile moved to ({self._x}, {self._y})")

    def interact(self) -> Optional[str]:
        """
        Interact with the game environment (e.g., hit walls, obstacles).

        Returns:
            A string describing the interaction result, or None if no interaction occurred
        """
        # In a real implementation, this would check for collisions with walls or other objects
        # For now, we'll just print a message to indicate interaction
        print("Projectile interacted with environment")
        return "Interaction completed"