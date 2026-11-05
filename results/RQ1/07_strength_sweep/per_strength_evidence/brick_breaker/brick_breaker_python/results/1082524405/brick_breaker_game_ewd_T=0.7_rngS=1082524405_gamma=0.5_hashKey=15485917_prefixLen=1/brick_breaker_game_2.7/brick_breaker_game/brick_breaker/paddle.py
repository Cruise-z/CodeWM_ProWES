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

    def move(self, delta_x: float) -> None:
        """Move the paddle horizontally.

        Args:
            delta_x: The amount to move the paddle horizontally.
                      Positive values move right, negative values move left.
        """
        self.x += delta_x
        
        # Ensure the paddle stays within screen boundaries
        # Assuming screen width is 800 (common default)
        screen_width: float = 800.0
        if self.x < 0:
            self.x = 0.0
        elif self.x > screen_width - self.width:
            self.x = screen_width - self.width