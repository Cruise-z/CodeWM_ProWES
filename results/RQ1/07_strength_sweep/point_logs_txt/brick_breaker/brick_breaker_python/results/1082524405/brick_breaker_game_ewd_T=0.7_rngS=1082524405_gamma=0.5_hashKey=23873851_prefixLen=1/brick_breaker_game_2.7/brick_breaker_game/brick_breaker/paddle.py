"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10,
                 speed: float = 7.0) -> None:
        """Initialize the paddle.

        Args:
            x: Initial x-coordinate of the paddle.
            y: Initial y-coordinate of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
            speed: Speed at which the paddle moves.
        """
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: str, screen_width: int) -> None:
        """Move the paddle horizontally within screen bounds.

        Args:
            direction: The direction to move ('left' or 'right').
            screen_width: The width of the game screen.
        """
        if direction == 'left':
            self.rect.x -= self.speed
        elif direction == 'right':
            self.rect.x += self.speed
            
        # Keep paddle within screen bounds
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width