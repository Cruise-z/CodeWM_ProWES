"""
Paddle implementation for the Brick Breaker game.

This module defines the Paddle class responsible for managing the paddle's
position, movement, and boundary constraints within the game.
"""

import pygame
from typing import Union


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: int = 8) -> None:
        """
        Initialize the paddle with position, size, and speed.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
            speed: Speed of the paddle movement (default: 8)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: str) -> None:
        """
        Move the paddle left or right within game boundaries.

        Args:
            direction: Direction to move ('left' or 'right')
        """
        if direction == "left":
            self.x -= self.speed
        elif direction == "right":
            self.x += self.speed
        
        # Update the rectangle position
        self.rect.x = int(self.x)

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal screen boundaries.

        Args:
            screen_width: Width of the game screen
        """
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width
            
        # Update the rectangle position
        self.rect.x = int(self.x)