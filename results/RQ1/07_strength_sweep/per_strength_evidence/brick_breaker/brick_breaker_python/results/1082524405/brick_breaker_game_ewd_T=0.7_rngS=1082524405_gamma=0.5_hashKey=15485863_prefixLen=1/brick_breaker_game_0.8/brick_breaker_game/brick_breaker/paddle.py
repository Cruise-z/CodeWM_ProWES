"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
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
            width (float): Width of the paddle (default: 80.0).
            height (float): Height of the paddle (default: 10.0).
            speed (float): Horizontal movement speed of the paddle (default: 8.0).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, screen_width: float) -> None:
        """
        Move the paddle left or right within screen boundaries.
        
        Args:
            direction (str): Movement direction ('left' or 'right').
            screen_width (float): Width of the game screen.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
        else:
            raise ValueError("Direction must be 'left' or 'right'")
        
        # Ensure paddle stays within screen boundaries
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the paddle.
        
        Returns:
            Tuple[float, float, float, float]: A tuple representing 
            (left, top, width, height) of the paddle's bounding box.
        """
        return (self.x, self.y, self.width, self.height)