"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game.
    
    Attributes:
        rect: A pygame.Rect representing the paddle's position and size.
        speed: Horizontal movement speed of the paddle.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """Initialize the paddle with position, size, and speed.
        
        Args:
            x: Initial x-coordinate of the paddle center.
            y: Initial y-coordinate of the paddle center.
            width: Width of the paddle (default: 100).
            height: Height of the paddle (default: 15).
            speed: Horizontal movement speed (default: 8.0).
        """
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        self.speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement).
        """
        self.rect.x += self.speed * direction

    def keep_in_bounds(self, screen_width: int) -> None:
        """Keep the paddle within the screen boundaries.
        
        Args:
            screen_width: Width of the game screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width