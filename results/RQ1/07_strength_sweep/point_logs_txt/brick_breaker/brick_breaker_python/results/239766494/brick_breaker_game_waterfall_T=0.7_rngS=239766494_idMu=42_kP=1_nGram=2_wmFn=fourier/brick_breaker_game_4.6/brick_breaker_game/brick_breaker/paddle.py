"""Paddle entity for the brick breaker game."""

import pygame
from typing import Union


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float = 350, y: float = 550, width: int = 100, height: int = 10):
        """Initialize the paddle.
        
        Args:
            x: Initial x position of the paddle.
            y: Initial y position of the paddle.
            width: Width of the paddle.
            height: Height of the paddle.
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = 8

    def move(self, direction: Union[int, float]) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement).
        """
        self.rect.x += direction * self.speed

    def set_position(self, x: float) -> None:
        """Set the paddle's x position.
        
        Args:
            x: New x position.
        """
        self.rect.x = x

    def get_position(self) -> float:
        """Get the paddle's current x position.
        
        Returns:
            The x position of the paddle.
        """
        return self.rect.x