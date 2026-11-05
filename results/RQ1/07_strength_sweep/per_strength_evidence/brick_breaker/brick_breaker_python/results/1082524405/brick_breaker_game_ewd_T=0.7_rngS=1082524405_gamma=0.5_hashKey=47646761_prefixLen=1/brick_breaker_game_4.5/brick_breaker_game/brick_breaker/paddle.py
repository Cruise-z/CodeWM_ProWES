"""
Paddle module for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
position, and boundary constraints within the game.
"""

from typing import Union


class Paddle:
    """
    Represents a paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to prevent the ball from falling below it.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 10.0) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 10.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        
        # Movement speed (pixels per frame)
        self.speed = 8.0

    def move(self, direction: Union[int, float]) -> None:
        """
        Move the paddle horizontally.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += direction * self.speed

    def get_rect(self) -> tuple:
        """
        Get the bounding rectangle of the paddle.
        
        Returns:
            A tuple representing (left, top, width, height) of the paddle's bounding box
        """
        return (self.x, self.y, self.width, self.height)

    def get_position(self) -> tuple:
        """
        Get the current position of the paddle.
        
        Returns:
            A tuple containing (x, y) coordinates of the paddle's top-left corner
        """
        return (self.x, self.y)

    def constrain_to_bounds(self, min_x: float, max_x: float) -> None:
        """
        Constrain the paddle's position within horizontal boundaries.
        
        Args:
            min_x: Minimum allowed x-coordinate
            max_x: Maximum allowed x-coordinate
        """
        # Prevent paddle from moving too far left
        if self.x < min_x:
            self.x = min_x
            
        # Prevent paddle from moving too far right
        if self.x + self.width > max_x:
            self.x = max_x - self.width