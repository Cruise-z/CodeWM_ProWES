"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player-controlled
paddle in the game, including its position, size, and movement behavior.
"""

from typing import Optional


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 20.0) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 20.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = 8.0  # Movement speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed

    def get_position(self) -> tuple[float, float]:
        """
        Get the current position of the paddle.

        Returns:
            A tuple containing (x, y) coordinates of the top-left corner
        """
        return (self.x, self.y)

    def get_bounds(self) -> tuple[float, float, float, float]:
        """
        Get the bounding box of the paddle.

        Returns:
            A tuple containing (x, y, width, height) representing the paddle's bounds
        """
        return (self.x, self.y, self.width, self.height)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the position of the paddle.

        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y

    def get_center_x(self) -> float:
        """
        Get the x-coordinate of the paddle's center.

        Returns:
            The x-coordinate of the paddle's center
        """
        return self.x + self.width / 2

    def clamp_to_bounds(self, min_x: float, max_x: float, min_y: float, max_y: float) -> None:
        """
        Clamp the paddle's position within the specified bounds.

        Args:
            min_x: Minimum allowed x-coordinate
            max_x: Maximum allowed x-coordinate
            min_y: Minimum allowed y-coordinate
            max_y: Maximum allowed y-coordinate
        """
        self.x = max(min_x, min(self.x, max_x - self.width))
        self.y = max(min_y, min(self.y, max_y - self.height))