"""Ball entity for the Brick Breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """
        Initialize the ball.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            dx: Horizontal velocity of the ball
            dy: Vertical velocity of the ball
        """
        self.x = x
        self.y = y
        self.dx = dx
        self.dy = dy
        self.radius = 10

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.

        Args:
            direction: The direction of the bounce ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.dx = -self.dx
        elif direction == 'vertical':
            self.dy = -self.dy
        else:
            raise ValueError("Direction must be 'horizontal' or 'vertical'")