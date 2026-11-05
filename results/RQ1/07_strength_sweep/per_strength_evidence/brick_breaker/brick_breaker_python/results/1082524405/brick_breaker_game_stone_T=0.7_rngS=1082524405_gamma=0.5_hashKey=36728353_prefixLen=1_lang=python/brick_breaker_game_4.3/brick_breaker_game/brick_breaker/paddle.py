"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, position: Tuple[int, int], width: int = 80, height: int = 10):
        """
        Initialize the paddle.

        Args:
            position: Initial position (x, y) of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.width = width
        self.height = height
        self.position = list(position)
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular representation of the paddle.

        Returns:
            pygame.Rect representing the paddle's position and size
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
        """
        Move the paddle horizontally.

        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.position[0] += direction * 5
        self._rect = None  # Invalidate cached rect

    def set_position(self, x: int, y: int) -> None:
        """
        Set the paddle's position directly.

        Args:
            x: New x coordinate
            y: New y coordinate
        """
        self.position[0] = x
        self.position[1] = y
        self._rect = None  # Invalidate cached rect