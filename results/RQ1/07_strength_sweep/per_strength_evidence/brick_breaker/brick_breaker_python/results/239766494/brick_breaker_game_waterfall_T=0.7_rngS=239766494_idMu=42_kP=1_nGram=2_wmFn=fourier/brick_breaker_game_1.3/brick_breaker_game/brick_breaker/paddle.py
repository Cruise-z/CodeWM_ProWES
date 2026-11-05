"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """Initialize the paddle.
        
        Args:
            x: Initial x coordinate of the paddle's center
            y: Initial y coordinate of the paddle's center
            width: Width of the paddle
            height: Height of the paddle
            speed: Movement speed of the paddle
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle left or right.
        
        Args:
            direction: -1 to move left, 1 to move right, 0 to stay still
        """
        self.rect.x += self.speed * direction

    def keep_in_bounds(self, screen_width: int) -> None:
        """Keep the paddle within the screen boundaries.
        
        Args:
            screen_width: Width of the screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width