"""
Paddle implementation for the Brick Breaker game.

This module defines the Paddle class responsible for managing the paddle's
position, movement, and boundary constraints within the game.
"""

from typing import Union


class Paddle:
    """Represents a paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 10.0) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 10.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.velocity = 8.0

    def move(self, direction: str) -> None:
        """
        Move the paddle left or right.

        Args:
            direction: The direction to move - either 'left' or 'right'
        """
        if direction == 'left':
            self.x -= self.velocity
        elif direction == 'right':
            self.x += self.velocity

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)