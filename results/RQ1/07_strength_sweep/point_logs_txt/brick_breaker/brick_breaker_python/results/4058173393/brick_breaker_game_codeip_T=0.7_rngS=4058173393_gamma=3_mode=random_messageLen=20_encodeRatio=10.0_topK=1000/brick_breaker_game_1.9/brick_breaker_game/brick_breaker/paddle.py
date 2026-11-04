"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0):
        """Initialize the paddle.

        Args:
            x: Initial x coordinate of the paddle center.
            y: Initial y coordinate of the paddle center.
            width: Width of the paddle.
            height: Height of the paddle.
            speed: Movement speed of the paddle.
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.speed = speed
        self.original_speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.rect.x += direction * self.speed

    def keep_in_bounds(self, screen_width: int) -> None:
        """Keep the paddle within screen boundaries.

        Args:
            screen_width: Width of the screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
        elif self.rect.right > screen_width:
            self.rect.right = screen_width

    def reset(self, x: float, y: float) -> None:
        """Reset the paddle to initial position.

        Args:
            x: New x coordinate for the paddle center.
            y: New y coordinate for the paddle center.
        """
        self.rect.x = x - self.width // 2
        self.rect.y = y - self.height // 2