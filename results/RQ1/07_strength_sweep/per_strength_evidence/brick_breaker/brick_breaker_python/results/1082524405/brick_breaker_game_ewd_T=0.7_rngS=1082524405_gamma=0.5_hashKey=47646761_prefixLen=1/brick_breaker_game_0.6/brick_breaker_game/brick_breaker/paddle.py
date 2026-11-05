"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to prevent the ball from falling below the screen.
    """

    def __init__(self, x: float, y: float, width: int, height: int, speed: int = 8) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle
            height: Height of the paddle
            speed: Speed at which the paddle moves
        """
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x, y, width, height)
        
    def move(self, dx: float) -> None:
        """
        Move the paddle horizontally by the given distance.
        
        Args:
            dx: Horizontal displacement (positive = right, negative = left)
        """
        # Calculate new position
        new_x = self.rect.x + dx
        
        # Ensure paddle stays within screen boundaries
        # Assuming screen width is 800 (standard for this game)
        if new_x < 0:
            new_x = 0
        elif new_x > 800 - self.width:
            new_x = 800 - self.width
            
        # Update position
        self.rect.x = new_x