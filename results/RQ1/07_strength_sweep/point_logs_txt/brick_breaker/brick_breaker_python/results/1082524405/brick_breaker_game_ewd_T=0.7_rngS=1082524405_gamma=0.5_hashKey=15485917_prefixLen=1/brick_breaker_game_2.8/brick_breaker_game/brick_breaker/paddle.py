"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which represents the player-controlled
paddle in the game. The paddle moves horizontally to bounce the ball.
"""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: The initial x-coordinate of the paddle.
            y: The initial y-coordinate of the paddle.
            width: The width of the paddle.
            height: The height of the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally.

        Args:
            delta_x: The amount to move the paddle horizontally.
                     Positive values move right, negative values move left.
        """
        self.x += delta_x

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.

        Returns:
            A tuple containing (x, y, width, height) representing the paddle's bounds.
        """
        return (self.x, self.y, self.width, self.height)