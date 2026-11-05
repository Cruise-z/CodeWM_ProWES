"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: int, y: int, width: int = 80, height: int = 10, speed: int = 8):
        """Initialize the paddle.

        Args:
            x: Initial x coordinate of the paddle
            y: Initial y coordinate of the paddle
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        self.rect.x = self.x

    def set_position(self, x: int, y: int) -> None:
        """Set the paddle position directly.

        Args:
            x: New x coordinate
            y: New y coordinate
        """
        self.x = x
        self.y = y
        self.rect.x = x
        self.rect.y = y

    def get_center(self) -> Tuple[int, int]:
        """Get the center coordinates of the paddle.

        Returns:
            A tuple containing (center_x, center_y)
        """
        return (self.x + self.width // 2, self.y + self.height // 2)