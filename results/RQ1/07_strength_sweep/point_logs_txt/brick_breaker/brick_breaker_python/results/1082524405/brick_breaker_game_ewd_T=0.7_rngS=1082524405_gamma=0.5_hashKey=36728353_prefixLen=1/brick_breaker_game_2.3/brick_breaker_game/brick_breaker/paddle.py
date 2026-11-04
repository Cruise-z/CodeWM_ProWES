"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, position: Tuple[int, int] = (400, 550),
                 width: int = 100,
                 height: int = 10,
                 color: Tuple[int, int, int] = (255, 255, 255),
                 speed: int = 8):
        """Initialize the paddle.

        Args:
            position: Initial position of the paddle (x, y).
            width: Width of the paddle.
            height: Height of the paddle.
            color: RGB color tuple for the paddle.
            speed: Movement speed of the paddle.
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self.color = color
        self.speed = speed
        self._rect = None

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangular bounding box of the paddle.

        Returns:
            pygame.Rect: The rectangle representing the paddle's position and size.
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
        self.position[0] += direction * self.speed
        self._rect = None  # Invalidate cached rect

    def clamp_to_bounds(self, screen_width: int) -> None:
        """Keep the paddle within screen bounds.

        Args:
            screen_width: Width of the screen.
        """
        if self.position[0] < 0:
            self.position[0] = 0
        elif self.position[0] > screen_width - self.width:
            self.position[0] = screen_width - self.width
        self._rect = None  # Invalidate cached rect