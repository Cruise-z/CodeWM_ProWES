"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
        """
        Initialize the paddle with position, size, and movement speed.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.rect.x += direction * self.speed

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current top-left position of the paddle.

        Returns:
            A tuple containing (x, y) coordinates of the paddle's top-left corner
        """
        return (self.rect.x, self.rect.y)

    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position.

        Args:
            x: New x-coordinate
            y: New y-coordinate
        """
        self.rect.x = x
        self.rect.y = y

    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the screen boundaries.

        Args:
            screen_width: Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width