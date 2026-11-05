"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, position: Tuple[float, float], width: int = 100, height: int = 15,
                 color: Tuple[int, int, int] = (255, 255, 255), speed: int = 5):
        """Initialize the paddle.
        
        Args:
            position: Initial position of the paddle (x, y).
            width: Width of the paddle.
            height: Height of the paddle.
            color: RGB color tuple for the paddle.
            speed: Movement speed of the paddle.
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self.color = color
        self.speed = speed
        self.rect = pygame.Rect(
            self.position[0],
            self.position[1],
            self.width,
            self.height
        )

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.position[0] += direction * self.speed
        self.rect.x = int(self.position[0])

    def get_rect(self) -> pygame.Rect:
        """Get the rectangular boundary of the paddle.
        
        Returns:
            The rectangle representing the paddle's bounds.
        """
        return self.rect

    def set_bounds(self, min_x: int, max_x: int) -> None:
        """Set horizontal bounds for the paddle.
        
        Args:
            min_x: Minimum x-coordinate allowed.
            max_x: Maximum x-coordinate allowed.
        """
        self.position[0] = max(min_x, min(max_x - self.width, self.position[0]))
        self.rect.x = int(self.position[0])