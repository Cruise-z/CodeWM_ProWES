"""Ball entity for the brick breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0, speed: float = 5.0):
        """Initialize the ball with position, radius, and speed.

        Args:
            x: Initial x coordinate of the ball center
            y: Initial y coordinate of the ball center
            radius: Radius of the ball (default: 10.0)
            speed: Movement speed of the ball (default: 5.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed = speed
        self.dx = speed
        self.dy = -speed

    def move(self) -> None:
        """Move the ball based on its current velocity."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, direction: str) -> None:
        """Change the ball's direction based on collision.

        Args:
            direction: Direction of bounce ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.dx = -self.dx
        elif direction == 'vertical':
            self.dy = -self.dy
        else:
            raise ValueError("Direction must be 'horizontal' or 'vertical'")

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.

        Returns:
            Tuple of (x, y) coordinates
        """
        return (self.x, self.y)

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the ball.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x - self.radius
        top = self.y - self.radius
        right = self.x + self.radius
        bottom = self.y + self.radius
        return (left, top, right, bottom)