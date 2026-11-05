"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking.
"""

from typing import Optional


class Paddle:
    """
    Represents a paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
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
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8

    def move(self, delta_x: float) -> None:
        """
        Move the paddle horizontally by the given amount.
        
        Args:
            delta_x: Amount to move the paddle horizontally
        """
        self.x += delta_x
        
        # Ensure the paddle stays within the game boundaries
        # Assuming the game window width is 800 pixels
        if self.x < 0:
            self.x = 0
        elif self.x > 800 - self.width:
            self.x = 800 - self.width