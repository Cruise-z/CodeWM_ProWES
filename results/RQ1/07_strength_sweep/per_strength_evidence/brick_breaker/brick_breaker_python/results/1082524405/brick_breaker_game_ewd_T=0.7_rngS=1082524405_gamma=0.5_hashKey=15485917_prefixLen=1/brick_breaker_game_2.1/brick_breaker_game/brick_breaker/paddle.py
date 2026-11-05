"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the paddle with position and dimensions.

        Args:
            x: The initial x-coordinate of the paddle.
            y: The initial y-coordinate of the paddle.
            width: The width of the paddle.
            height: The height of the paddle.
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = 8.0

    def move_left(self) -> None:
        """Move the paddle to the left."""
        self.x -= self.speed

    def move_right(self) -> None:
        """Move the paddle to the right."""
        self.x += self.speed

    def keep_in_bounds(self, screen_width: float) -> None:
        """Keep the paddle within the screen boundaries.

        Args:
            screen_width: The width of the game screen.
        """
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width