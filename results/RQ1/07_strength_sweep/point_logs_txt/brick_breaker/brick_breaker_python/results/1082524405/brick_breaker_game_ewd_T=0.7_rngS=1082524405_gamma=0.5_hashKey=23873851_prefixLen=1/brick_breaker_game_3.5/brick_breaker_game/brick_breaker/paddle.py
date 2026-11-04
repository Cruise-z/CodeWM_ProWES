"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: int = 8):
        """Initialize the paddle.

        Args:
            x: Initial x position of the paddle.
            y: Initial y position of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
            speed: Speed at which the paddle moves.
        """
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)
        self.color = (0, 255, 0)  # Green color

    def move(self, direction: str, screen_width: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move ('left' or 'right').
            screen_width: Width of the game screen to enforce boundaries.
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

    def reset_position(self, x: float, y: float) -> None:
        """Reset the paddle's position.

        Args:
            x: New x position.
            y: New y position.
        """
        self.rect.x = x
        self.rect.y = y