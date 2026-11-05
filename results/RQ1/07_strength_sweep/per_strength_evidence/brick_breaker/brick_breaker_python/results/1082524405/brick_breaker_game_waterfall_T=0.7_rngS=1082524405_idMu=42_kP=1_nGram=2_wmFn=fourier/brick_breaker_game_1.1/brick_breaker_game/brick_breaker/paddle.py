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

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle's top-left corner.
            y (float): Initial y-coordinate of the paddle's top-left corner.
            width (float): Width of the paddle. Defaults to 80.0.
            height (float): Height of the paddle. Defaults to 10.0.
            speed (float): Movement speed of the paddle. Defaults to 8.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, screen_width: float) -> None:
        """
        Move the paddle horizontally within screen boundaries.
        
        Args:
            direction (str): Direction to move, either 'left' or 'right'.
            screen_width (float): Width of the game screen for boundary checking.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within screen boundaries
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width