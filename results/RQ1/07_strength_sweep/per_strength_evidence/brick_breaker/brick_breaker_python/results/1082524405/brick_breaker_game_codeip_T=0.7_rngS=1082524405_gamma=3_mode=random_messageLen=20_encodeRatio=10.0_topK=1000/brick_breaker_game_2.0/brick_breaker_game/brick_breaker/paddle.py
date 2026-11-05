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

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: int = 8):
        """
        Initialize the Paddle with starting position and movement properties.
        
        Args:
            x (float): Initial x-coordinate of the paddle's center.
            y (float): Initial y-coordinate of the paddle's center.
            width (int): Width of the paddle (default: 100).
            height (int): Height of the paddle (default: 15).
            speed (int): Horizontal movement speed of the paddle (default: 8).
        """
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create a rectangle representing the paddle's position and size
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        
    def move(self, direction: str) -> None:
        """
        Move the paddle horizontally in the specified direction.
        
        Args:
            direction (str): The direction to move. Should be 'left' or 'right'.
        """
        if direction == 'left':
            self.rect.x -= self.speed
        elif direction == 'right':
            self.rect.x += self.speed
            
    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Ensure the paddle stays within the horizontal boundaries of the screen.
        
        Args:
            screen_width (int): The width of the game screen.
        """
        if self.rect.left < 0:
            self.rect.left = 0
        if self.rect.right > screen_width:
            self.rect.right = screen_width
            
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current center position of the paddle.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the paddle's center.
        """
        return (self.rect.centerx, self.rect.centery)