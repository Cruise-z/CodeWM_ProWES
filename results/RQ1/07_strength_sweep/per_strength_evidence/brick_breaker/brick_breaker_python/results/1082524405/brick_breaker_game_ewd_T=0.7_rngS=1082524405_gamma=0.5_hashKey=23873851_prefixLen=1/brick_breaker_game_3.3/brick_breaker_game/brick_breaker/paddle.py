"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """Initialize the paddle.

        Args:
            x: Initial x position of the paddle center
            y: Initial y position of the paddle center
            width: Width of the paddle
            height: Height of the paddle
            speed: Speed at which the paddle moves
        """
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.color = (0, 255, 0)  # Green color

    def move(self, direction: str, screen_width: int) -> None:
        """Move the paddle horizontally.

        Args:
            direction: Either 'left' or 'right' to specify movement direction
            screen_width: Width of the game screen for boundary checking
        """
        if direction == 'left':
            self.rect.x -= self.speed
        elif direction == 'right':
            self.rect.x += self.speed
            
        # Keep paddle within screen bounds
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width

    def reset_position(self, x: float, y: float) -> None:
        """Reset the paddle's position.

        Args:
            x: New x position for the paddle center
            y: New y position for the paddle center
        """
        self.rect.x = x - self.width // 2
        self.rect.y = y - self.height // 2