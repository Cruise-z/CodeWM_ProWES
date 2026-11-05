"""Paddle entity module for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0):
        """Initialize the paddle with position, dimensions, and speed.

        Args:
            x: Initial x-coordinate of the paddle.
            y: Initial y-coordinate of the paddle.
            width: Width of the paddle (default: 80).
            height: Height of the paddle (default: 10).
            speed: Movement speed of the paddle (default: 6.0).
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle left or right.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no move).
        """
        self.rect.x += self.speed * direction

    def keep_in_bounds(self, screen_width: int) -> None:
        """Ensure the paddle stays within the screen boundaries.

        Args:
            screen_width: Width of the game screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width