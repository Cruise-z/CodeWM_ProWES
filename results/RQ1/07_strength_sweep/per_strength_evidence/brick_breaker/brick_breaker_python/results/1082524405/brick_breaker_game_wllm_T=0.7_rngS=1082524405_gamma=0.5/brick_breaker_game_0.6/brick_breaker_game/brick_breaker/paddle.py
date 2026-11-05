"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 10.0)
            speed: Horizontal movement speed (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, max_x: float) -> None:
        """
        Move the paddle horizontally within the game boundaries.
        
        Args:
            direction: String indicating movement direction ('left' or 'right')
            max_x: Maximum x-coordinate allowed (right boundary of the game area)
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
        else:
            raise ValueError("Direction must be either 'left' or 'right'")
        
        # Ensure paddle stays within game boundaries
        if self.x < 0:
            self.x = 0
        if self.x + self.width > max_x:
            self.x = max_x - self.width

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the paddle's bounding rectangle for collision detection.
        
        Returns:
            Tuple representing (x, y, width, height) of the paddle
        """
        return (self.x, self.y, self.width, self.height)