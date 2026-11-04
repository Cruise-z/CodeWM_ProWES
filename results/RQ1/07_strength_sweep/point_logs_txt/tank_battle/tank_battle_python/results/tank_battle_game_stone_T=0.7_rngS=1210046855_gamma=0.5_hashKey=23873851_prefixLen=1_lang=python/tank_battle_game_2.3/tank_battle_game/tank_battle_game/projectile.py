"""Projectile movement and interaction module for the tank battle game."""

from typing import Tuple


class Projectile:
    """Represents a projectile entity in the game."""

    def __init__(
        self, 
        position: Tuple[float, float] = (0.0, 0.0),
        velocity: Tuple[float, float] = (0.0, 0.0)
    ) -> None:
        """Initialize the projectile with a starting position and velocity.

        Args:
            position: The initial position of the projectile as (x, y) coordinates.
                      Defaults to (0.0, 0.0).
            velocity: The velocity vector (dx, dy) of the projectile.
                      Defaults to (0.0, 0.0) which means no movement.
        """
        self._position = position
        self._velocity = velocity

    def move(self) -> None:
        """Update the projectile's position based on its velocity."""
        self._position = (
            self._position[0] + self._velocity[0],
            self._position[1] + self._velocity[1]
        )

    def interact(self) -> None:
        """Handle interactions of the projectile with the environment.
        
        This could include terrain effects, enemy hits, etc.
        For now, it's a placeholder method.
        """
        # In a more complex implementation, this might check for collisions
        # or apply physics like gravity
        pass

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the projectile.
        
        Returns:
            The current position as (x, y) coordinates.
        """
        return self._position

    def get_velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the projectile.
        
        Returns:
            The current velocity as (dx, dy) coordinates.
        """
        return self._velocity

    def set_velocity(self, velocity: Tuple[float, float]) -> None:
        """Set the velocity of the projectile.
        
        Args:
            velocity: The new velocity vector (dx, dy) for the projectile.
        """
        self._velocity = velocity