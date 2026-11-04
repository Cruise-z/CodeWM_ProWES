"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 6.0):
        """Initialize the paddle.

        Args:
            x: Initial x coordinate of the paddle center
            y: Initial y coordinate of the paddle center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 6.0)
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.speed = speed
        self.original_speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.rect.x += self.speed * direction

    def set_position(self, x: float, y: float) -> None:
        """Set the paddle position.

        Args:
            x: New x coordinate for the paddle center
            y: New y coordinate for the paddle center
        """
        self.rect.x = x - self.width // 2
        self.rect.y = y - self.height // 2

    def get_center_x(self) -> float:
        """Get the x-coordinate of the paddle's center.

        Returns:
            float: The x-coordinate of the paddle's center
        """
        return self.rect.centerx

    def reset(self, x: float, y: float) -> None:
        """Reset the paddle to initial position.

        Args:
            x: New x coordinate for the paddle center
            y: New y coordinate for the paddle center
        """
        self.rect.x = x - self.width // 2
        self.rect.y = y - self.height // 2