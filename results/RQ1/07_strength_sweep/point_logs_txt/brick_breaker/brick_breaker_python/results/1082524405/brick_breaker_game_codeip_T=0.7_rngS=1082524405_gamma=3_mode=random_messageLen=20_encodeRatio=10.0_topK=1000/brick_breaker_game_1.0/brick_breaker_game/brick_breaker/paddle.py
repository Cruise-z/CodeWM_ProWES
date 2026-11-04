"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: int, y: int, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (int): Initial x-coordinate of the paddle's top-left corner.
            y (int): Initial y-coordinate of the paddle's top-left corner.
            width (int): Width of the paddle (default: 100).
            height (int): Height of the paddle (default: 15).
            speed (float): Horizontal movement speed of the paddle (default: 8.0).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        self.color = (255, 255, 255)  # White color
        
    def move(self, direction: str) -> None:
        """
        Move the paddle horizontally in the specified direction.
        
        Args:
            direction (str): Direction to move - 'left' or 'right'.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
    def get_rect(self) -> pygame.Rect:
        """
        Get the rectangular bounding box of the paddle.
        
        Returns:
            pygame.Rect: Rectangle representing the paddle's position and size.
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)
        
    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width (int): The width of the game screen.
        """
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width