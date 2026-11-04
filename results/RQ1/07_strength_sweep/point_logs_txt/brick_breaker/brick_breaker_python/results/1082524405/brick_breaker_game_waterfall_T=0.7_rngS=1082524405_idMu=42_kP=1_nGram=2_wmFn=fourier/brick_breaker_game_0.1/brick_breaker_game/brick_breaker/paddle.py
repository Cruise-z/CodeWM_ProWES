"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to bounce the ball back toward the bricks.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x (float): Initial x-coordinate of the paddle's top-left corner
            y (float): Initial y-coordinate of the paddle's top-left corner
            width (float): Width of the paddle, defaults to 80.0
            height (float): Height of the paddle, defaults to 10.0
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8.0  # Movement speed
        
    def move(self, direction: str, max_x: float) -> None:
        """
        Move the paddle horizontally within screen bounds.
        
        Args:
            direction (str): The direction to move ('left' or 'right')
            max_x (float): Maximum x-coordinate allowed (screen width)
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep paddle within screen bounds
        if self.x < 0:
            self.x = 0
        if self.x + self.width > max_x:
            self.x = max_x - self.width
            
    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the paddle's bounding rectangle for collision detection.
        
        Returns:
            Tuple[float, float, float, float]: A tuple representing 
            (x, y, width, height) of the paddle
        """
        return (self.x, self.y, self.width, self.height)