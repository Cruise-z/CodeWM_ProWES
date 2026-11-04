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

    def clamp_to_bounds(self, screen_width: int) -> None:
        """Keep the paddle within screen boundaries.

        Args:
            screen_width: Width of the screen to constrain the paddle within.
        """
        if self.position[0] < 0:
            self.position[0] = 0
        elif self.position[0] > screen_width - self.width:
            self.position[0] = screen_width - self.width
        self._rect = None  # Invalidate cached rect