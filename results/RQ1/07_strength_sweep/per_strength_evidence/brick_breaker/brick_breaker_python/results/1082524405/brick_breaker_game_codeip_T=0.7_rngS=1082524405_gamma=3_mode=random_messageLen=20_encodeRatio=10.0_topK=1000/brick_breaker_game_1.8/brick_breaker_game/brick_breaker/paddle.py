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
    within the game screen boundaries.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10, speed: float = 8.0):
        """
        Initialize the Paddle with starting position and movement properties.
        
        Args:
            x (float): Initial x-coordinate of the paddle's center.
            y (float): Initial y-coordinate of the paddle's center.
            width (int): Width of the paddle (default: 80).
            height (int): Height of the paddle (default: 10).
            speed (float): Horizontal movement speed of the paddle (default: 8.0).
        """
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create a rectangle representing the paddle's position and size
        self.rect = pygame.Rect(x - width // 2, y - height // 2, width, height)
        
    def move(self, direction: str) -> None:
        """
        Move the paddle left or right based on the given direction.
        
        Args:
            direction (str): The direction to move - 'left' or 'right'.
        """
        if direction == 'left':
            self.rect.x -= self.speed
        elif direction == 'right':
            self.rect.x += self.speed
            
    def keep_in_bounds(self, screen_width: int) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width (int): Width of the game screen.
        """
        # Ensure paddle doesn't go off the left side
        if self.rect.left < 0:
            self.rect.left = 0
            
        # Ensure paddle doesn't go off the right side
        if self.rect.right > screen_width:
            self.rect.right = screen_width
            
    def get_position(self) -> Tuple[float, float]:
        """
        Get the current center position of the paddle.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the paddle's center.
        """
        return (self.rect.centerx, self.rect.centery)
        
    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position.
        
        Args:
            x (float): New x-coordinate for the paddle's center.
            y (float): New y-coordinate for the paddle's center.
        """
        self.rect.center = (x, y)