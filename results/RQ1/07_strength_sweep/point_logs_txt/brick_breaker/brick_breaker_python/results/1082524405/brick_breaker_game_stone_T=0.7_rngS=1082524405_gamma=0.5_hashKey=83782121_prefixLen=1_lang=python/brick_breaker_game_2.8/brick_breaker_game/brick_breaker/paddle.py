"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can be moved horizontally
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: float, height: float, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle.
            y (float): Initial y-coordinate of the paddle.
            width (float): Width of the paddle.
            height (float): Height of the paddle.
            speed (float): Speed at which the paddle moves. Defaults to 8.0.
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
            direction (str): The direction to move the paddle.
                             Expected values are 'left' or 'right'.
            screen_width (float): The width of the game screen.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Ensure paddle stays within screen bounds
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width