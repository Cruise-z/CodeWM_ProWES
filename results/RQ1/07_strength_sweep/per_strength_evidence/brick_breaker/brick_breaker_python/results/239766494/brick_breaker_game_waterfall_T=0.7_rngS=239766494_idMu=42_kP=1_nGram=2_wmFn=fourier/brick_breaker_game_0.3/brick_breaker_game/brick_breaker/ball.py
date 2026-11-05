"""Ball entity for the brick breaker game."""

import math
from typing import Tuple, Final


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """Initialize the ball with position and radius.

        Args:
            x: Initial x-coordinate of the ball.
            y: Initial y-coordinate of the ball.
            radius: Radius of the ball (default: 10.0).
        """
        self.x: Final[float] = x
        self.y: Final[float] = y
        self.radius: Final[float] = radius
        self.velocity_x: float = 0.0
        self.velocity_y: float = 0.0
        self.speed: float = 5.0

    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.velocity_x = -self.velocity_x
        if vertical:
            self.velocity_y = -self.velocity_y

    def set_velocity(self, angle_degrees: float) -> None:
        """Set the ball's velocity based on an angle.

        Args:
            angle_degrees: Angle in degrees from which to calculate velocity.
        """
        angle_rad = math.radians(angle_degrees)
        self.velocity_x = self.speed * math.cos(angle_rad)
        self.velocity_y = self.speed * math.sin(angle_rad)

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.

        Returns:
            A tuple containing (x, y) coordinates.
        """
        return (self.x, self.y)

    def get_radius(self) -> float:
        """Get the radius of the ball.

        Returns:
            The radius of the ball.
        """
        return self.radius