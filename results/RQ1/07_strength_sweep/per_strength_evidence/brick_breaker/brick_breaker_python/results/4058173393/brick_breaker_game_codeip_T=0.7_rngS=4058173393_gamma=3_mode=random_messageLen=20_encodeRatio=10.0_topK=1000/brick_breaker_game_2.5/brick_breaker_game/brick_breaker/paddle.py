"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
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
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.rect.x += direction * self.speed

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.

        Returns:
            A tuple containing the x and y coordinates of the paddle's center.
        """
        return (self.rect.centerx, self.rect.centery)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the paddle.

        Args:
            x: New x-coordinate of the paddle.
            y: New y-coordinate of the paddle.
        """
        self.rect.x = x
        self.rect.y = y