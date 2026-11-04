"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """Initialize the paddle.

        Args:
            x: Initial x coordinate of the paddle
            y: Initial y coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
            speed: Movement speed of the paddle
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        self.rect.x = int(self.x)

    def set_position(self, x: float) -> None:
        """Set the paddle's x position directly.

        Args:
            x: New x coordinate for the paddle
        """
        self.x = x
        self.rect.x = int(self.x)

    def get_center_x(self) -> float:
        """Get the x coordinate of the paddle's center.

        Returns:
            float: The x coordinate of the paddle's center
        """
        return self.x + self.width / 2

    def get_bounds(self) -> Tuple[float, float]:
        """Get the left and right boundaries of the paddle.

        Returns:
            Tuple[float, float]: Left and right boundary coordinates
        """
        return (self.x, self.x + self.width)