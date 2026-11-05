"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""
    
    def __init__(self, x: float, y: float, width: int = 100, height: int = 15):
        """Initialize the paddle with position and dimensions.
        
        Args:
            x: Initial x coordinate of the paddle center
            y: Initial y coordinate of the paddle center
            width: Width of the paddle (default: 100)
            height: Height of the paddle (default: 15)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8.0
        self.color = (255, 255, 255)
    
    def move(self, direction: str, screen_width: int) -> None:
        """Move the paddle horizontally within screen bounds.
        
        Args:
            direction: Movement direction ('left' or 'right')
            screen_width: Width of the game screen for boundary checking
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep paddle within screen bounds
        if self.x < self.width / 2:
            self.x = self.width / 2
        elif self.x > screen_width - self.width / 2:
            self.x = screen_width - self.width / 2
    
    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area occupied by the paddle.
        
        Returns:
            pygame.Rect: Rectangle representing the paddle's area
        """
        return pygame.Rect(
            self.x - self.width / 2,
            self.y - self.height / 2,
            self.width,
            self.height
        )
    
    def reset_position(self, x: float, y: float) -> None:
        """Reset the paddle to a new position.
        
        Args:
            x: New x coordinate of the paddle center
            y: New y coordinate of the paddle center
        """
        self.x = x
        self.y = y