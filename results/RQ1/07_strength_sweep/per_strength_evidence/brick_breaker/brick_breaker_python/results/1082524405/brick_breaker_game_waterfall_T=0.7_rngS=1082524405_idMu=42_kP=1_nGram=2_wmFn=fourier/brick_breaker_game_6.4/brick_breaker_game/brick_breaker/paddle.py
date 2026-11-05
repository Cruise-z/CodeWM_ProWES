"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, position: Tuple[int, int], width: int = 100, 
                 height: int = 15, color: Tuple[int, int, int] = (255, 255, 255)):
        """
        Initialize a new paddle.
        
        Args:
            position: Initial position of the paddle (x, y)
            width: Width of the paddle
            height: Height of the paddle
            color: RGB color tuple for the paddle
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self.color = color
        
        # Create a rectangle representation for collision detection
        self.rect = pygame.Rect(
            self.position[0],
            self.position[1],
            self.width,
            self.height
        )

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.position[0] += direction * 5  # Move 5 pixels per step
        
        # Update the rectangle position
        self.rect.x = self.position[0]

    def get_bounds(self, screen_width: int) -> Tuple[int, int]:
        """
        Get the valid x-coordinate range for the paddle.
        
        Args:
            screen_width: Width of the game screen
            
        Returns:
            Tuple of (min_x, max_x) representing valid x-coordinates
        """
        min_x = 0
        max_x = screen_width - self.width
        return (min_x, max_x)

    def constrain_to_bounds(self, screen_width: int) -> None:
        """
        Constrain the paddle's position to stay within screen boundaries.
        
        Args:
            screen_width: Width of the game screen
        """
        min_x, max_x = self.get_bounds(screen_width)
        
        # Ensure paddle stays within screen bounds
        if self.position[0] < min_x:
            self.position[0] = min_x
        elif self.position[0] > max_x:
            self.position[0] = max_x
            
        # Update the rectangle position
        self.rect.x = self.position[0]