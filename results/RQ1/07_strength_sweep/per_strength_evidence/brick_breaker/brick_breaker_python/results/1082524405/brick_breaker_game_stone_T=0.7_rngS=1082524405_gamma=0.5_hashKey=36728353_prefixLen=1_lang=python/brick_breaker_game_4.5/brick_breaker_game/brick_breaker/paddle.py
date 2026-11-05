"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0):
        """
        Initialize the paddle.

        Args:
            x: Initial x coordinate
            y: Initial y coordinate
            width: Width of the paddle
            height: Height of the paddle
            speed: Movement speed of the paddle
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = speed
        self._color = (255, 255, 255)  # White color

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.rect.x += self.speed * direction

    @property
    def color(self) -> Tuple[int, int, int]:
        """Get the color of the paddle."""
        return self._color

    @color.setter
    def color(self, value: Tuple[int, int, int]) -> None:
        """Set the color of the paddle."""
        self._color = value