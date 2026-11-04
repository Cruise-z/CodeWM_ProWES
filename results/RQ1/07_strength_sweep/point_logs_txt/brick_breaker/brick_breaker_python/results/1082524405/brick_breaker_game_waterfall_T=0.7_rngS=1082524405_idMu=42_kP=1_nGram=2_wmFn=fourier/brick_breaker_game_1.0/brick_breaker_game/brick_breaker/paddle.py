"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to bounce the ball back to the bricks.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 15.0, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 15.0)
            speed: Horizontal movement speed (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, screen_width: float) -> None:
        """
        Move the paddle horizontally within screen boundaries.
        
        Args:
            direction: String indicating movement direction ('left' or 'right')
            screen_width: Width of the game screen for boundary checking
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within screen boundaries
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the paddle's rectangle representation for collision detection.
        
        Returns:
            A tuple representing (x, y, width, height) of the paddle
        """
        return (self.x, self.y, self.width, self.height)