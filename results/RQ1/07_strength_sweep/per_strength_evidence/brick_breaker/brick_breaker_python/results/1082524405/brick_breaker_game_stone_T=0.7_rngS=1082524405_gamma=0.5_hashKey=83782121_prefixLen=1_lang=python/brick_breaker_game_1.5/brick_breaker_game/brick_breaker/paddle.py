"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize the paddle with position, size, and movement speed.

        Args:
            x (float): Initial x-coordinate of the paddle center.
            y (float): Initial y-coordinate of the paddle center.
            width (int): Width of the paddle.
            height (int): Height of the paddle.
            speed (float): Movement speed of the paddle.
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: str, screen_width: int) -> None:
        """
        Move the paddle left or right within screen boundaries.

        Args:
            direction (str): The direction to move ('left' or 'right').
            screen_width (int): The width of the game screen.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep the paddle within screen bounds
        self.x = max(self.width // 2, min(screen_width - self.width // 2, self.x))
        
        # Update the rectangle position
        self.rect.x = int(self.x - self.width // 2)
        self.rect.y = int(self.y - self.height // 2)