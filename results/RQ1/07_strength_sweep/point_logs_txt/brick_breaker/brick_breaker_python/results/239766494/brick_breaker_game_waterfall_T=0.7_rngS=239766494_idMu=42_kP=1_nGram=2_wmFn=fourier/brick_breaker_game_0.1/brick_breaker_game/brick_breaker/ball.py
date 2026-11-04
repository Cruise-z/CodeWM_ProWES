"""Ball entity for the brick breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, radius: float = 10.0, speed: float = 5.0):
        """Initialize the ball with position, size, and speed.

        Args:
            x: Initial x-coordinate of the ball center.
            y: Initial y-coordinate of the ball center.
            radius: Radius of the ball.
            speed: Speed of the ball movement.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.speed = speed
        self.dx = speed
        self.dy = -speed  # Start moving upward

    def move(self) -> None:
        """Move the ball according to its velocity."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.

        Returns:
            A tuple containing (x, y) coordinates of the ball center.
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the ball.

        Args:
            x: New x-coordinate of the ball center.
            y: New y-coordinate of the ball center.
        """
        self.x = x
        self.y = y

    def get_velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the ball.

        Returns:
            A tuple containing (dx, dy) velocity components.
        """
        return (self.dx, self.dy)

    def set_velocity(self, dx: float, dy: float) -> None:
        """Set the velocity of the ball.

        Args:
            dx: New horizontal velocity component.
            dy: New vertical velocity component.
        """
        self.dx = dx
        self.dy = dy

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the ball.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        left = self.x - self.radius
        top = self.y - self.radius
        right = self.x + self.radius
        bottom = self.y + self.radius
        return (left, top, right, bottom)