"""Paddle entity for the Brick Breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the paddle with position and dimensions.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8

    def move(self, direction: str) -> None:
        """Move the paddle horizontally.

        Args:
            direction: The direction to move ('left' or 'right')
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
        else:
            raise ValueError("Direction must be 'left' or 'right'")