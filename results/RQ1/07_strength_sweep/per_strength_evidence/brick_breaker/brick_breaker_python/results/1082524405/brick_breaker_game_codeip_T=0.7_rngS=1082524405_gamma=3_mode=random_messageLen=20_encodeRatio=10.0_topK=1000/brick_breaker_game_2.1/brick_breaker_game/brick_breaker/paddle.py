"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: int = 8):
        """Initialize the paddle with position, size, and movement speed.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner.
            y: Initial y-coordinate of the paddle's top-left corner.
            width: Width of the paddle (default: 80).
            height: Height of the paddle (default: 10).
            speed: Horizontal movement speed (default: 8).
        """
        self.width = width
        self.height = height
        self.rect = pygame.Rect(x, y, width, height)
        self.speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement).
        """
        self.rect.x += direction * self.speed

    def get_position(self) -> Tuple[float, float]:
        """Get the current top-left position of the paddle.
        
        Returns:
            A tuple containing (x, y) coordinates of the paddle's top-left corner.
        """
        return (self.rect.x, self.rect.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the paddle's position.
        
        Args:
            x: New x-coordinate for the paddle's top-left corner.
            y: New y-coordinate for the paddle's top-left corner.
        """
        self.rect.x = x
        self.rect.y = y

    def get_center_x(self) -> float:
        """Get the x-coordinate of the paddle's center.
        
        Returns:
            The x-coordinate of the paddle's center.
        """
        return self.rect.centerx