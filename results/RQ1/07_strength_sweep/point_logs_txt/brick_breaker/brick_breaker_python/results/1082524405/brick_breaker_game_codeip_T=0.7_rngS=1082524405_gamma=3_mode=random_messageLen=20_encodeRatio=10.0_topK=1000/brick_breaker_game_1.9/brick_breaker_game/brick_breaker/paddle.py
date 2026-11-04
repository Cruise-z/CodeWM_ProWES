"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: float = 8.0):
        """
        Initialize the Paddle with starting position and movement properties.
        
        Args:
            x (float): Initial x-coordinate of the paddle's top-left corner.
            y (float): Initial y-coordinate of the paddle's top-left corner.
            width (int): Width of the paddle (default: 100).
            height (int): Height of the paddle (default: 15).
            speed (float): Horizontal movement speed of the paddle (default: 8.0).
        """
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create a rectangle representing the paddle's position and size
        self.rect = pygame.Rect(x, y, width, height)
        
    def move(self, direction: str) -> None:
        """
        Move the paddle horizontally in the specified direction.
        
        Args:
            direction (str): Direction to move the paddle. 
                           Should be 'left' or 'right'.
        """
        if direction == 'left':
            self.rect.x -= self.speed
        elif direction == 'right':
            self.rect.x += self.speed
            
    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Ensure the paddle stays within the horizontal screen boundaries.
        
        Args:
            screen_width (int): The width of the game screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width
            
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current top-left position of the paddle.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the paddle's top-left corner.
        """
        return (self.rect.x, self.rect.y)