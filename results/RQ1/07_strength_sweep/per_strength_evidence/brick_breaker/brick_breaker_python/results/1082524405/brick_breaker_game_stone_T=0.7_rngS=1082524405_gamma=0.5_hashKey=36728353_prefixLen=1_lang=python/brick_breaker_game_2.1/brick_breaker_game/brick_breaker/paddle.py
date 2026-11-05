"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, position: Tuple[int, int], width: int = 80, height: int = 10):
        """Initialize the paddle with position, width, and height.

        Args:
            position: Initial position of the paddle (x, y).
            width: Width of the paddle.
            height: Height of the paddle.
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangular representation of the paddle.

        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size.
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.position[0],
                self.position[1],
                self.width,
                self.height
            )
        return self._rect

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.position[0] += direction * 5
        self._rect = None  # Invalidate cached rect

    def set_position(self, x: int, y: int) -> None:
        """Set the paddle's position explicitly.

        Args:
            x: New x coordinate.
            y: New y coordinate.
        """
        self.position[0] = x
        self.position[1] = y
        self._rect = None  # Invalidate cached rect

    def get_center_x(self) -> int:
        """Get the x-coordinate of the paddle's center.

        Returns:
            int: X-coordinate of the paddle's center.
        """
        return self.position[0] + self.width // 2