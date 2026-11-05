"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player-controlled
paddle that moves horizontally at the bottom of the screen.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally at the
    bottom of the screen. It can be moved left or right within screen bounds.
    """

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
        """
        self.x: float = x
        self.y: float = y
        self.width: int = width
        self.height: int = height
        self.speed: int = 5

    def move(self, direction: str) -> None:
        """
        Move the paddle horizontally in the specified direction.
        
        Args:
            direction: String indicating movement direction ('left' or 'right')
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        return (self.x, self.y, self.x + self.width, self.y + self.height)