"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """Initialize the paddle with position and dimensions.
        
        Args:
            x: Initial x coordinate of the paddle.
            y: Initial y coordinate of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height

    def move(self, delta_x: float) -> None:
        """Move the paddle horizontally.
        
        Args:
            delta_x: Change in x coordinate.
        """
        self.x += delta_x