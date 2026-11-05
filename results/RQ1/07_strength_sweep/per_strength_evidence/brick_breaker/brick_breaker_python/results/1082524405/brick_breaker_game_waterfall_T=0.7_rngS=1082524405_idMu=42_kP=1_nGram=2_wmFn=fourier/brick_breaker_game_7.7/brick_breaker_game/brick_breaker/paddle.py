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
            color: RGB color tuple of the paddle.
            speed: Speed of the paddle movement.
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
        
        # Update the rect position
        self.rect.x = self.position[0]

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.
        
        Returns:
            The (x, y) position of the paddle.
        """
        return tuple(self.position)

    def set_position(self, position: Tuple[float, float]) -> None:
        """Set the position of the paddle.
        
        Args:
            position: The new (x, y) position of the paddle.
        """
        self.position[:] = position
        self.rect.x = position[0]
        self.rect.y = position[1]

    def get_bounds(self) -> Tuple[int, int]:
        """Get the x-bounds of the paddle.
        
        Returns:
            The minimum and maximum x-coordinates of the paddle.
        """
        return (self.rect.left, self.rect.right)