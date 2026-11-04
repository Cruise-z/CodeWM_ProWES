"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which represents the player-controlled
paddle in the game. It handles the paddle's movement and boundary checking.
"""

import pygame
from typing import Tuple


class Paddle:
    """
    Represents the paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to prevent the ball from falling off the screen.
    """
    
    def __init__(self, x: float, y: float, width: float = 100.0, 
                 height: float = 15.0, speed: float = 8.0) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x coordinate of the paddle's top-left corner
            y: Initial y coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 15.0)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed
        
        # Create rectangle representation for collision detection
        self.rect = pygame.Rect(x, y, width, height)
    
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: -1 for left, 1 for right, 0 for no movement
        """
        self.x += self.speed * direction
        
        # Update the rectangle position
        self.rect.x = int(self.x)
    
    def set_position(self, x: float, y: float) -> None:
        """
        Set the paddle's position directly.
        
        Args:
            x: New x coordinate of the paddle's top-left corner
            y: New y coordinate of the paddle's top-left corner
        """
        self.x = x
        self.y = y
        self.rect.x = int(x)
        self.rect.y = int(y)
    
    def get_center(self) -> Tuple[float, float]:
        """
        Get the center coordinates of the paddle.
        
        Returns:
            A tuple containing (center_x, center_y) of the paddle
        """
        return (self.x + self.width / 2, self.y + self.height / 2)