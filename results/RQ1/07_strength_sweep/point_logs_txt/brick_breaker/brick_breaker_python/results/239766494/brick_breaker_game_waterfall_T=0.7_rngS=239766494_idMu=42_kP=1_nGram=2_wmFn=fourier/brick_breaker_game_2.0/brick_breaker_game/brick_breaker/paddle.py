"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, position: Tuple[int, int], width: int = 80, height: int = 10):
        """Initialize the paddle with position, width, and height.
        
        Args:
            position: Initial position of the paddle (x, y).
            width: Width of the paddle.
            height: Height of the paddle.
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self.rect = pygame.Rect(
            self.position[0],
            self.position[1],
            self.width,
            self.height
        )

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.position[0] += direction * 5
        self.rect.x = self.position[0]

    def keep_in_bounds(self, screen_width: int) -> None:
        """Keep the paddle within the screen boundaries.
        
        Args:
            screen_width: Width of the screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
            self.position[0] = self.rect.left
        elif self.rect.right > screen_width:
            self.rect.right = screen_width
            self.position[0] = self.rect.right - self.width