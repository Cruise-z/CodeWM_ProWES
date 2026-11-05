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
    within the game boundaries to bounce the ball.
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
        self.speed = 5.0  # Movement speed
        
    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction (int): Direction to move (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed
        
    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the paddle's bounding rectangle for collision detection.
        
        Returns:
            Tuple[float, float, float, float]: (x, y, width, height) 
            representing the paddle's bounding box
        """
        return (self.x, self.y, self.width, self.height)
        
    def set_bounds(self, min_x: float, max_x: float) -> None:
        """
        Set the horizontal movement bounds for the paddle.
        
        Args:
            min_x (float): Minimum x-coordinate allowed
            max_x (float): Maximum x-coordinate allowed
        """
        self.min_x = min_x
        self.max_x = max_x
        
    def constrain_to_bounds(self) -> None:
        """
        Constrain the paddle's position to its defined bounds.
        """
        if self.x < self.min_x:
            self.x = self.min_x
        elif self.x > self.max_x:
            self.x = self.max_x