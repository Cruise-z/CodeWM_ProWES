"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""
    
    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
        """Initialize the paddle.
        
        Args:
            x: Initial x position of the paddle
            y: Initial y position of the paddle
            width: Width of the paddle
            height: Height of the paddle
            speed: Movement speed of the paddle
        """
        self.width = width
        self.height = height
        self.x = x
        self.y = y
        self.speed = speed
        self.rect = pygame.Rect(x, y, width, height)
    
    def move(self, direction: str, screen_width: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Direction of movement ('left' or 'right')
            screen_width: Width of the game screen for boundary checking
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
        
        # Keep paddle within screen bounds
        self.x = max(0, min(self.x, screen_width - self.width))
        self.rect.x = int(self.x)
    
    def get_center(self) -> Tuple[float, float]:
        """Get the center position of the paddle.
        
        Returns:
            Tuple containing the center x and y coordinates
        """
        return (self.x + self.width / 2, self.y + self.height / 2)