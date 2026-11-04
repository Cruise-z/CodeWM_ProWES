"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 15) -> None:
        """
        Initialize a new Paddle instance.

        Args:
            x: The initial x-coordinate of the paddle's top-left corner
            y: The initial y-coordinate of the paddle's top-left corner
            width: The width of the paddle (default: 80)
            height: The height of the paddle (default: 15)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 6.0
        self.color = (255, 255, 255)  # White color

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.x += self.speed * direction

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular area of the paddle for collision detection.

        Returns:
            A pygame.Rect representing the paddle's bounding box
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)