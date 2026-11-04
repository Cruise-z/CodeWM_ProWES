"""Ball entity for the Brick Breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, radius: int = 10):
        """Initialize the ball with position and size.

        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed_x = 0.0
        self.speed_y = 0.0
        self.initial_speed = 5.0

    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        self.x += self.speed_x
        self.y += self.speed_y

    def bounce(self, direction: str) -> None:
        """Change the ball's direction upon collision.

        Args:
            direction: Direction of bounce ('horizontal', 'vertical', or 'both')
        """
        if direction == 'horizontal':
            self.speed_x = -self.speed_x
        elif direction == 'vertical':
            self.speed_y = -self.speed_y
        elif direction == 'both':
            self.speed_x = -self.speed_x
            self.speed_y = -self.speed_y

    def start_moving(self, angle_degrees: float) -> None:
        """Set the initial moving direction and speed of the ball.

        Args:
            angle_degrees: Angle in degrees from the horizontal axis
        """
        angle_rad = math.radians(angle_degrees)
        self.speed_x = self.initial_speed * math.cos(angle_rad)
        self.speed_y = self.initial_speed * math.sin(angle_rad)

    def get_rect(self) -> Tuple[float, float, float, float]:
        """Get the bounding rectangle of the ball.

        Returns:
            Tuple of (x, y, width, height) representing the ball's rectangle
        """
        diameter = 2 * self.radius
        return (self.x - self.radius, self.y - self.radius, diameter, diameter)