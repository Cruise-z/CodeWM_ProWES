"""Ball entity for the Brick Breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents a ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """Initialize the ball with position and velocity.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            dx: Horizontal velocity of the ball
            dy: Vertical velocity of the ball
        """
        self.x: float = x
        self.y: float = y
        self.dx: float = dx
        self.dy: float = dy
        self.radius: int = 10

    def move(self) -> None:
        """Update the ball's position based on its velocity."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy