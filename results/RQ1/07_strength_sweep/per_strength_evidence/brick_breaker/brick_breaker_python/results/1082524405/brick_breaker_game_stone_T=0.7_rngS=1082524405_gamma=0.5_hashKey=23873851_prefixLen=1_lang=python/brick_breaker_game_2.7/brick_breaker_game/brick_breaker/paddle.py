"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 7.0):
        """Initialize the paddle with position, size, and speed.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
            speed: Movement speed of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)

    def move(self, direction: str, screen_width: int) -> None:
        """Move the paddle horizontally within screen bounds.
        
        Args:
            direction: The direction to move ('left' or 'right')
            screen_width: The width of the game screen
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep paddle within screen bounds
        self.x = max(0, min(self.x, screen_width - self.width))
        self.rect.x = int(self.x)

    def get_center(self) -> float:
        """Get the x-coordinate of the paddle's center.
        
        Returns:
            The x-coordinate of the paddle's center
        """
        return self.x + self.width / 2