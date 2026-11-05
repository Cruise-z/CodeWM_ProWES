"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15,
                 speed: float = 8.0) -> None:
        """Initialize the paddle.

        Args:
            x: Initial x-coordinate of the paddle.
            y: Initial y-coordinate of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
            speed: Movement speed of the paddle.
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no move).
        """
        self.rect.x += direction * self.speed

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.

        Returns:
            A tuple containing (x, y) coordinates of the paddle's top-left corner.
        """
        return (self.rect.x, self.rect.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the paddle.

        Args:
            x: New x-coordinate of the paddle.
            y: New y-coordinate of the paddle.
        """
        self.rect.x = x
        self.rect.y = y

    def get_center_x(self) -> float:
        """Get the x-coordinate of the paddle's center.

        Returns:
            The x-coordinate of the paddle's center.
        """
        return self.rect.centerx