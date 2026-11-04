"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player-controlled
paddle that moves horizontally at the bottom of the screen.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and moves horizontally
    at the bottom of the screen to prevent the ball from falling.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 10.0, speed: float = 5.0) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 10.0)
            speed: Horizontal movement speed (default: 5.0)
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.speed: float = speed

    def move(self, direction: str) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: String indicating movement direction
                      ("left" or "right")
        """
        if direction == "left":
            self.x -= self.speed
        elif direction == "right":
            self.x += self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box coordinates of the paddle.
        
        Returns:
            Tuple of (x, y, width, height) representing the paddle's bounds
        """
        return (self.x, self.y, self.width, self.height)