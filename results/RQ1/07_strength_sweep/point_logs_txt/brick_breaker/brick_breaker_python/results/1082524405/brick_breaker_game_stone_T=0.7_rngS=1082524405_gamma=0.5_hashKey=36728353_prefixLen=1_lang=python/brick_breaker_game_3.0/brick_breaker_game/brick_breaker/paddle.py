"""Paddle entity for the brick breaker game."""

import pygame
from typing import Union


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10):
        """Initialize the paddle.

        Args:
            x: Initial x coordinate of the paddle.
            y: Initial y coordinate of the paddle.
            width: Width of the paddle (default: 80).
            height: Height of the paddle (default: 10).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8
        self.color = (255, 255, 255)  # White color

    def move(self, direction: Union[int, float]) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += direction * self.speed

    @property
    def rect(self) -> pygame.Rect:
        """Get the rectangular area of the paddle.

        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size.
        """
        return pygame.Rect(
            int(self.x),
            int(self.y),
            self.width,
            self.height
        )