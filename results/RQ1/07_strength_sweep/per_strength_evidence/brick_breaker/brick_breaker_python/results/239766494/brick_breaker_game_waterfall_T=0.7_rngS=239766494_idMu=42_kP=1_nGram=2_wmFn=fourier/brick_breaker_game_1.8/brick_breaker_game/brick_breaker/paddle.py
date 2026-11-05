"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """Initialize the paddle with position, size, and speed.
        
        Args:
            x: Initial x coordinate of the paddle center
            y: Initial y coordinate of the paddle center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.x += self.speed * direction
        self.rect.x = int(self.x - self.width // 2)

    def set_bounds(self, min_x: float, max_x: float) -> None:
        """Set the horizontal bounds for the paddle.
        
        Args:
            min_x: Minimum x coordinate allowed
            max_x: Maximum x coordinate allowed
        """
        self.x = max(min_x, min(max_x, self.x))
        self.rect.x = int(self.x - self.width // 2)