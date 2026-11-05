"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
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
        self.x += self.speed * direction
        self.rect.x = int(self.x)

    def keep_in_bounds(self, screen_width: int) -> None:
        """Keep the paddle within screen boundaries.

        Args:
            screen_width: Width of the screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
            self.x = float(self.rect.left)
        elif self.rect.right > screen_width:
            self.rect.right = screen_width
            self.x = float(self.rect.right - self.width)