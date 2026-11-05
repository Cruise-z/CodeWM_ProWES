"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking within the game.
"""

import pygame
from typing import Literal


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: int, y: int) -> None:
        """
        Initialize the paddle with position.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
        """
        self.rect = pygame.Rect(x, y, 80, 10)
        self.speed = 5

    def move(self, direction: Literal["left", "right"]) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: Direction to move the paddle ('left' or 'right')
        """
        if direction == "left":
            self.rect.x -= self.speed
        elif direction == "right":
            self.rect.x += self.speed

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