"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class responsible for handling
paddle movement and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0) -> None:
        """
        Initialize the paddle with position, size, and movement speed.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle left or right within screen boundaries.

        Args:
            direction: String indicating movement direction ('left' or 'right')
            screen_width: Width of the game screen for boundary checking
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within screen bounds
        self.x = max(0, min(self.x, screen_width - self.width))
        self.rect.x = int(self.x)

    def get_center_x(self) -> float:
        """
        Get the x-coordinate of the paddle's center.

        Returns:
            The x-coordinate of the paddle's center
        """
        return self.x + self.width / 2