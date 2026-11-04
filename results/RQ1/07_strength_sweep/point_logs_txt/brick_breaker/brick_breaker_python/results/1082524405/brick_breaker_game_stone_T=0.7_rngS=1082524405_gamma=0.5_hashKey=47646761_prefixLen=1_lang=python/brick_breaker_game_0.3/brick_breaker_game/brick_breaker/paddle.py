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

    def __init__(self, x: float, y: float, width: float, height: float, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
            speed: Movement speed of the paddle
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
            max_x: Maximum x-coordinate allowed (right edge of game area)
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within horizontal bounds
        self.x = max(0, min(self.x, max_x - self.width))

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            Tuple of (x, y, width, height) representing the paddle's bounds
        """
        return (self.x, self.y, self.width, self.height)