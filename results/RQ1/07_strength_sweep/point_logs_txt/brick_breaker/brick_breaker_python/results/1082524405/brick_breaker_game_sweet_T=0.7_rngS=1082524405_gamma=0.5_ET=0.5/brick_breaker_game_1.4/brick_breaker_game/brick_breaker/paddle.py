"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which represents the player-controlled
paddle at the bottom of the screen.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can be moved horizontally
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally by the specified amount.
        
        Args:
            delta_x: Amount to move the paddle horizontally
        """
        self.x += delta_x