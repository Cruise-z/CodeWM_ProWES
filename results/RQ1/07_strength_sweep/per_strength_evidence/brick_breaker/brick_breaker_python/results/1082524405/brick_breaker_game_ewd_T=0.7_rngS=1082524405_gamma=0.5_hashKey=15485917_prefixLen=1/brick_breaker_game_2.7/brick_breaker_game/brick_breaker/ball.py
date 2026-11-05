"""Ball entity for the brick breaker game."""

from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """Initialize the ball with position and velocity.

        Args:
            x: The initial x-coordinate of the ball.
            y: The initial y-coordinate of the ball.
            dx: The horizontal velocity of the ball.
            dy: The vertical velocity of the ball.
        """
        self.x: float = x
        self.y: float = y
        self.dx: float = dx
        self.dy: float = dy
        self.radius: float = 10.0

    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Reverse the ball's velocity in the specified directions.

        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy