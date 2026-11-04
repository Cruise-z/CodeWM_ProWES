"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 80.0,
                 height: float = 10.0, speed: float = 8.0,
                 color: Tuple[int, int, int] = (255, 255, 255)):
        """Initialize the paddle.

        Args:
            x: Initial x position of the paddle.
            y: Initial y position of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
            speed: Movement speed of the paddle.
            color: RGB color tuple of the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.color = color
        self._rect = None

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no move).
        """
        self.x += self.speed * direction

    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area of the paddle.

        Returns:
            pygame.Rect representing the paddle's boundaries.
        """
        if self._rect is None:
            self._rect = pygame.Rect(
                self.x,
                self.y,
                self.width,
                self.height
            )
        else:
            self._rect.x = self.x
            self._rect.y = self.y
        return self._rect

    def set_bounds(self, min_x: float, max_x: float) -> None:
        """Set the horizontal bounds for the paddle.

        Args:
            min_x: Minimum x position.
            max_x: Maximum x position.
        """
        self.x = max(min_x, min(self.x, max_x))
        self._rect = None