"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player-controlled
paddle that bounces the ball back to break bricks.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to bounce the ball back toward the bricks.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 10.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height

    def move(self, dx: float, dy: float) -> None:
        """
        Move the paddle by the specified offset.
        
        Args:
            dx: Offset to move the paddle horizontally
            dy: Offset to move the paddle vertically
        """
        self.x += dx
        self.y += dy