"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which represents the player-controlled
paddle at the bottom of the screen.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the brick breaker game.
    
    The paddle is controlled by the player and moves horizontally at the
    bottom of the screen. It can collide with the ball to bounce it back.
    """

    def __init__(self, x: float, y: float, width: float, height: float):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: The initial x-coordinate of the paddle's top-left corner.
            y: The initial y-coordinate of the paddle's top-left corner.
            width: The width of the paddle.
            height: The height of the paddle.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            delta_x: The amount to move the paddle horizontally.
                     Positive values move right, negative values move left.
        """
        self.x += delta_x