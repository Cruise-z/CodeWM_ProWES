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
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.color = (255, 255, 255)  # White color
        
    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction
        
    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area of the paddle.
        
        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)
        
    def reset_position(self, x: float, y: float) -> None:
        """Reset the paddle to a new position.
        
        Args:
            x: New x position
            y: New y position
        """
        self.x = x
        self.y = y
        
    def clamp_to_bounds(self, min_x: float, max_x: float) -> None:
        """Keep the paddle within horizontal bounds.
        
        Args:
            min_x: Minimum allowed x position
            max_x: Maximum allowed x position
        """
        self.x = max(min_x, min(self.x, max_x))