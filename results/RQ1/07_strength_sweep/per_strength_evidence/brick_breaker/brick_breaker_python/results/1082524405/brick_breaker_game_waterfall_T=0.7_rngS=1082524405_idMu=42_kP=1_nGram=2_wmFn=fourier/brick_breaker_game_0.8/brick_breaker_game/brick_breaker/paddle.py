"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary checking.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 15.0, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 15.0)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, max_x: float) -> None:
        """
        Move the paddle horizontally within game boundaries.
        
        Args:
            direction: String indicating movement direction ('left' or 'right')
            max_x: Maximum x-coordinate allowed (right boundary of the screen)
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
        else:
            raise ValueError("Direction must be 'left' or 'right'")
            
        # Ensure paddle stays within left boundary (x=0)
        if self.x < 0:
            self.x = 0
            
        # Ensure paddle stays within right boundary
        if self.x > max_x - self.width:
            self.x = max_x - self.width

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the paddle.
        
        Returns:
            Tuple of (x, y, width, height) representing the paddle's rectangle
        """
        return (self.x, self.y, self.width, self.height)