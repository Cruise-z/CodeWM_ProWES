"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10,
                 speed: float = 8.0) -> None:
        """Initialize the paddle with position, size, and speed.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8.0)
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
            direction: Either 'left' or 'right'
            screen_width: Width of the game screen
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within screen bounds
        self.x = max(0, min(self.x, screen_width - self.width))
        self.rect.x = int(self.x)

    def get_rect(self) -> pygame.Rect:
        """Get the pygame.Rect representation of the paddle.
        
        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size
        """
        return self.rect