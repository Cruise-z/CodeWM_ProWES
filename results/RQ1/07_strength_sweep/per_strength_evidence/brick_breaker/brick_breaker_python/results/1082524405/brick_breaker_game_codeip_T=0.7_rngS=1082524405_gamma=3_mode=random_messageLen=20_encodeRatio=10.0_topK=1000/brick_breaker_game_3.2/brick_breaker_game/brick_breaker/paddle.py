"""Paddle entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: int = 8):
        """Initialize the paddle with position, size, and movement speed.
        
        Args:
            x: Initial x-coordinate of the paddle center
            y: Initial y-coordinate of the paddle center
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
            speed: Movement speed of the paddle (default: 8)
        """
        self.width = width
        self.height = height
        self.speed = speed
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: -1 to move left, 1 to move right, 0 to stay still
        """
        self.rect.x += direction * self.speed

    def get_position(self) -> Tuple[float, float]:
        """Get the current center position of the paddle.
        
        Returns:
            Tuple of (x, y) coordinates of the paddle's center
        """
        return (self.rect.centerx, self.rect.centery)

    def keep_in_bounds(self, screen_width: int) -> None:
        """Keep the paddle within the screen boundaries.
        
        Args:
            screen_width: Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width