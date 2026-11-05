"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player-controlled
paddle in the game, including its position, size, and movement behavior.
"""

from typing import Optional


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10) -> None:
        """
        Initialize the paddle with position and dimensions.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.speed: int = 5

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed

    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position directly.

        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.x = x
        self.y = y

    def get_bounds(self) -> tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (
            self.x,
            self.y,
            self.x + self.width,
            self.y + self.height
        )