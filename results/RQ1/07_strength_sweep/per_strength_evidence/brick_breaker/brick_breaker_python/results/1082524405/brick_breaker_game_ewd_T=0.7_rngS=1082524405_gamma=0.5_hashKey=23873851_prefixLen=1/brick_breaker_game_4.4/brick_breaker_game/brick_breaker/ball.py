"""Ball entity for the Brick Breaker game."""

import math
from typing import Tuple

Vector2D = Tuple[float, float]


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, position: Vector2D = (400, 300), velocity: Vector2D = (0, 0)):
        """Initialize the ball with a position and velocity.

        Args:
            position: Initial position of the ball (x, y).
            velocity: Initial velocity of the ball (dx, dy).
        """
        self._position = position
        self._velocity = velocity
        self._radius = 10

    @property
    def position(self) -> Vector2D:
        """Get the current position of the ball."""
        return self._position

    @position.setter
    def position(self, value: Vector2D) -> None:
        """Set the position of the ball."""
        self._position = value

    @property
    def velocity(self) -> Vector2D:
        """Get the current velocity of the ball."""
        return self._velocity

    @velocity.setter
    def velocity(self, value: Vector2D) -> None:
        """Set the velocity of the ball."""
        self._velocity = value

    @property
    def radius(self) -> int:
        """Get the radius of the ball."""
        return self._radius

    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        x, y = self._position
        dx, dy = self._velocity
        self._position = (x + dx, y + dy)

    def bounce(self, normal: Vector2D) -> None:
        """Bounce the ball off a surface with the given normal vector.

        Args:
            normal: The normal vector of the surface the ball hit.
        """
        # Normalize the normal vector
        normal_length = math.sqrt(normal[0]**2 + normal[1]**2)
        if normal_length > 0:
            normal = (normal[0]/normal_length, normal[1]/normal_length)
        else:
            normal = (0, 1)  # Default to downward bounce if no valid normal
        
        # Calculate dot product of velocity and normal
        dot_product = self._velocity[0]*normal[0] + self._velocity[1]*normal[1]
        
        # Calculate reflected velocity
        reflection_x = self._velocity[0] - 2 * dot_product * normal[0]
        reflection_y = self._velocity[1] - 2 * dot_product * normal[1]
        
        # Apply the reflection
        self._velocity = (reflection_x, reflection_y)