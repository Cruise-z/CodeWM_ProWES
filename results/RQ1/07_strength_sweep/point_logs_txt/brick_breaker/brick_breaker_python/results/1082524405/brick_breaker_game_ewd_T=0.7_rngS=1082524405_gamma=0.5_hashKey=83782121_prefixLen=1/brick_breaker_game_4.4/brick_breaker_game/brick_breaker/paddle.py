"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the paddle
controlled by the player, including its movement and boundary constraints.
"""

from typing import Union


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Paddle instance.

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

    def move(self, distance: Union[int, float]) -> None:
        """
        Move the paddle horizontally by the given distance.

        Args:
            distance: Horizontal distance to move the paddle
                      (positive values move right, negative values move left)
        """
        self.x += distance