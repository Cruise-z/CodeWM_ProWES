"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player-controlled
paddle that bounces the ball back to break bricks.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and bounces the ball back
    to break bricks.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 15.0) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 15.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height

    def move(self, dx: float, dy: float) -> None:
        """
        Move the paddle by the specified amounts.
        
        Args:
            dx: Change in x-coordinate
            dy: Change in y-coordinate
        """
        self.x += dx
        self.y += dy