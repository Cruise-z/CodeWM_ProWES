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
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = speed
        self._original_x = x

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.rect.x += self.speed * direction

    def reset(self) -> None:
        """Reset the paddle to its original position."""
        self.rect.x = self._original_x

    def get_bounds(self) -> Tuple[int, int]:
        """Get the left and right boundaries of the paddle.

        Returns:
            A tuple containing (left_bound, right_bound).
        """
        return (self.rect.left, self.rect.right)