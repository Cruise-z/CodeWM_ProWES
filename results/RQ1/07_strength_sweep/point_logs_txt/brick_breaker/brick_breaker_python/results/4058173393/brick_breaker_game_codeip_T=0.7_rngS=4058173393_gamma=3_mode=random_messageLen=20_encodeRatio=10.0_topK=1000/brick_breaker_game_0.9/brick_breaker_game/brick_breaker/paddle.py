"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0):
        """Initialize the paddle.

        Args:
            x: Initial x position of the paddle.
            y: Initial y position of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
            speed: Movement speed of the paddle.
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
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += direction * self.speed
        self.rect.x = int(self.x)

    def set_position(self, x: float) -> None:
        """Set the paddle's x position directly.

        Args:
            x: New x position for the paddle.
        """
        self.x = x
        self.rect.x = int(self.x)

    def get_bounds(self) -> Tuple[int, int]:
        """Get the left and right bounds of the paddle.

        Returns:
            A tuple containing (left_bound, right_bound).
        """
        return (int(self.x), int(self.x + self.width))