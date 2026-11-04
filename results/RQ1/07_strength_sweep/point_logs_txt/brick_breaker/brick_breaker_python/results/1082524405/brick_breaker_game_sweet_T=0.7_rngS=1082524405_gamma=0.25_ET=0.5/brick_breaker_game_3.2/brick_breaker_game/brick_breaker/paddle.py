"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's position,
movement, and boundary constraints.
"""

from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 10.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height

    def move(self, dx: float, dy: float) -> None:
        """
        Move the paddle by the specified amounts.

        Args:
            dx: Amount to move horizontally
            dy: Amount to move vertically
        """
        self.x += dx
        self.y += dy

    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position directly.

        Args:
            x: New x-coordinate of the paddle's top-left corner
            y: New y-coordinate of the paddle's top-left corner
        """
        self.x = x
        self.y = y

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the paddle's bounding box coordinates.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )