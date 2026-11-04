"""Ball entity for the brick breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0):
        """Initialize the ball with position and radius.

        Args:
            x: Initial x coordinate of the ball center
            y: Initial y coordinate of the ball center
            radius: Radius of the ball
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = 0.0
        self.velocity_y = 0.0

    def move(self) -> None:
        """Move the ball based on its velocity."""
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.

        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.velocity_x = -self.velocity_x
        if vertical:
            self.velocity_y = -self.velocity_y

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.

        Returns:
            A tuple containing (x, y) coordinates of the ball center
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the ball.

        Args:
            x: New x coordinate of the ball center
            y: New y coordinate of the ball center
        """
        self.x = x
        self.y = y

    def set_velocity(self, velocity_x: float, velocity_y: float) -> None:
        """Set the velocity of the ball.

        Args:
            velocity_x: New horizontal velocity
            velocity_y: New vertical velocity
        """
        self.velocity_x = velocity_x
        self.velocity_y = velocity_y

    def get_velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the ball.

        Returns:
            A tuple containing (velocity_x, velocity_y) velocities
        """
        return (self.velocity_x, self.velocity_y)

    def reset(self, x: float, y: float) -> None:
        """Reset the ball to a new position with zero velocity.

        Args:
            x: New x coordinate of the ball center
            y: New y coordinate of the ball center
        """
        self.set_position(x, y)
        self.set_velocity(0.0, 0.0)