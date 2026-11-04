"""Paddle entity for the brick breaker game."""

import pygame
from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, start_position: Tuple[int, int] = (350, 550), 
                 width: int = 100, height: int = 10) -> None:
        """Initialize the paddle.
        
        Args:
            start_position: Initial position of the paddle (x, y)
            width: Width of the paddle
            height: Height of the paddle
        """
        self.rect = pygame.Rect(start_position[0], start_position[1], width, height)
        self.speed = 8
        self.color = (255, 255, 255)  # White color
        
    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction: Direction to move (-1 for left, 1 for right)
        """
        self.rect.x += direction * self.speed
        
    def set_bounds(self, screen_width: int) -> None:
        """Ensure the paddle stays within screen boundaries.
        
        Args:
            screen_width: Width of the game screen
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width