"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: int, y: int, width: int = 80, height: int = 10, speed: int = 8):
        """Initialize the paddle.

        Args:
            x: Initial x coordinate of the paddle's top-left corner.
            y: Initial y coordinate of the paddle's top-left corner.
            width: Width of the paddle (default: 80).
            height: Height of the paddle (default: 10).
            speed: Speed of the paddle movement (default: 8).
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
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.x += self.speed * direction
        self.rect.x = self.x

    def set_position(self, x: int, y: int) -> None:
        """Set the paddle's position.

        Args:
            x: New x coordinate of the paddle's top-left corner.
            y: New y coordinate of the paddle's top-left corner.
        """
        self.x = x
        self.y = y
        self.rect.x = x
        self.rect.y = y

    def get_bounds(self) -> Tuple[int, int, int, int]:
        """Get the paddle's bounding box coordinates.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        return (self.rect.left, self.rect.top, self.rect.right, self.rect.bottom)