"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the paddle with position and dimensions.

        Args:
            x: Initial x-coordinate of the paddle.
            y: Initial y-coordinate of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8

    def move_left(self) -> None:
        """Move the paddle to the left."""
        self.x -= self.speed

    def move_right(self) -> None:
        """Move the paddle to the right."""
        self.x += self.speed

    def keep_in_bounds(self, screen_width: float) -> None:
        """Keep the paddle within screen boundaries.

        Args:
            screen_width: The width of the game screen.
        """
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width