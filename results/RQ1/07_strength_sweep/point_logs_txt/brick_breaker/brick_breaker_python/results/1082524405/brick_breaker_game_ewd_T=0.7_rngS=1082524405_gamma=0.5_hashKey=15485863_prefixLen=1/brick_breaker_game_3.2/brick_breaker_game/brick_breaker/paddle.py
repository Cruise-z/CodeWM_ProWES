"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0) -> None:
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
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: str) -> None:
        """
        Move the paddle horizontally in the specified direction.

        Args:
            direction: Either 'left' or 'right' to specify movement direction
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
        
        # Update the rect for collision detection
        self.rect.x = int(self.x)

    def get_position(self) -> Tuple[float, float]:
        """
        Get the current position of the paddle.

        Returns:
            Tuple of (x, y) coordinates
        """
        return (self.x, self.y)

    def get_bounds(self) -> Tuple[int, int]:
        """
        Get the left and right bounds of the paddle.

        Returns:
            Tuple of (left_bound, right_bound)
        """
        return (self.rect.left, self.rect.right)