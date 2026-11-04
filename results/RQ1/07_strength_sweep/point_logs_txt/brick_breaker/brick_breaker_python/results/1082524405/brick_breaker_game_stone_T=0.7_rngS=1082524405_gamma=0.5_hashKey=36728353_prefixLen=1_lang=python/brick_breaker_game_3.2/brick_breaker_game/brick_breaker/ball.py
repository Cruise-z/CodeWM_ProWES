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
        """Move the ball by its velocity vector."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.

        Returns:
            A tuple containing (x, y) coordinates of the ball center
        """
        return (self.x, self.y)

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the ball.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x - self.radius
        top = self.y - self.radius
        right = self.x + self.radius
        bottom = self.y + self.radius
        return (left, top, right, bottom)

    def reset(self, x: float, y: float) -> None:
        """Reset the ball to a new position with initial velocity.

        Args:
            x: New x coordinate of the ball center
            y: New y coordinate of the ball center
        """
        self.x = x
        self.y = y
        self.dx = self.speed
        self.dy = -self.speed