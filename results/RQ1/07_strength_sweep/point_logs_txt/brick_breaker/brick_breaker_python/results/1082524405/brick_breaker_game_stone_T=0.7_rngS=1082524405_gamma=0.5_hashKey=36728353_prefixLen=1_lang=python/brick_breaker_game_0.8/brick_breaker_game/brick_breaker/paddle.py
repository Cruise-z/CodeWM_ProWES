"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10) -> None:
        """
        Initialize the paddle with position and size.

        Args:
            x: Initial x coordinate of the paddle center
            y: Initial y coordinate of the paddle center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 5.0
        self._rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    @property
    def rect(self) -> pygame.Rect:
        """
        Get the rectangular area of the paddle.

        Returns:
            A pygame.Rect representing the paddle's bounding box
        """
        return self._rect

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.

        Args:
            direction: -1 to move left, 1 to move right, 0 to stay still
        """
        self.x += self.speed * direction
        self._rect.x = int(self.x - self.width // 2)
        
    def set_position(self, x: float) -> None:
        """
        Set the paddle's x position directly.

        Args:
            x: New x coordinate for the paddle center
        """
        self.x = x
        self._rect.x = int(self.x - self.width // 2)
        
    def get_center_x(self) -> float:
        """
        Get the x coordinate of the paddle's center.

        Returns:
            The x coordinate of the paddle's center
        """
        return self.x
        
    def get_bounds(self) -> Tuple[int, int]:
        """
        Get the left and right boundaries of the paddle.

        Returns:
            A tuple containing (left_bound, right_bound)
        """
        left_bound = self._rect.left
        right_bound = self._rect.right
        return (left_bound, right_bound)