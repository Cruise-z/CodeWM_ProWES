"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and rendering within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize the paddle with position and dimensions.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8.0
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally by delta_x pixels.

        Args:
            delta_x: Amount to move the paddle horizontally (positive = right, negative = left)
        """
        self.x += delta_x
        # Keep the paddle within the screen boundaries
        # Assuming screen width is 800 (as used in game.py)
        if self.x < 0:
            self.x = 0
        elif self.x > 700:  # 800 - self.width
            self.x = 700
        self.rect.x = int(self.x)