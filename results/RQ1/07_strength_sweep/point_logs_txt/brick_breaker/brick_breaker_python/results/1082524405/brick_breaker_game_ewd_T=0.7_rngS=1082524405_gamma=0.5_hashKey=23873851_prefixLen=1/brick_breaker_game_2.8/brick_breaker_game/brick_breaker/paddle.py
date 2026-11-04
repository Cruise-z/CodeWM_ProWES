"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, position: Tuple[int, int], width: int = 80,
                 height: int = 10, color: Tuple[int, int, int] = (255, 255, 255),
                 speed: int = 6) -> None:
        """Initialize the paddle.

        Args:
            position: Initial position of the paddle (x, y).
            width: Width of the paddle.
            height: Height of the paddle.
            color: RGB color tuple for the paddle.
            speed: Movement speed of the paddle.
        """
        self.width = width
        self.height = height
        self.color = color
        self.speed = speed
        self.rect = pygame.Rect(position[0] - width // 2, position[1] - height // 2,
                               width, height)

    def move(self, direction: str) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move ('left' or 'right').
        """
        if direction == 'left':
            self.rect.x -= self.speed
        elif direction == 'right':
            self.rect.x += self.speed

    def keep_in_bounds(self, screen_width: int) -> None:
        """Ensure the paddle stays within screen boundaries.

        Args:
            screen_width: Width of the game screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width