"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0) -> None:
        """
        Initialize the paddle with position, size, and speed.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        self.rect.x = int(self.x)

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Ensure the paddle stays within the screen boundaries.

        Args:
            screen_width: Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
            self.x = self.rect.left
        elif self.rect.right > screen_width:
            self.rect.right = screen_width
            self.x = self.rect.right - self.width