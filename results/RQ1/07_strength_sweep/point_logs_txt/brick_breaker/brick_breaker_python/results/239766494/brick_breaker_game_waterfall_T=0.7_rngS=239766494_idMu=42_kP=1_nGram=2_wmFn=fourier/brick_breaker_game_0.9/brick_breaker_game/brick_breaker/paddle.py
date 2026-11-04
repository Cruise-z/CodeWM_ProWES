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
        self.speed = 8

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Movement direction. Positive values move right,
                       negative values move left.
        """
        self.x += direction * self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the paddle.
        
        Returns:
            A tuple containing (x, y, width, height) representing the paddle's bounds.
        """
        return (self.x, self.y, self.width, self.height)