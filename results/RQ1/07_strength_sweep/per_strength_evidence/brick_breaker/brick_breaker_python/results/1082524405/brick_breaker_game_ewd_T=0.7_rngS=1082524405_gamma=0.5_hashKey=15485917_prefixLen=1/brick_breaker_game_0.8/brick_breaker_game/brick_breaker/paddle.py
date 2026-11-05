"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game world.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to bounce the ball back to the bricks.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 15.0, speed: float = 8.0):
        """
        Initialize a new Paddle instance.
        
        Args:
            x: Initial x-coordinate of the paddle's top-left corner
            y: Initial y-coordinate of the paddle's top-left corner
            width: Width of the paddle (default: 100.0)
            height: Height of the paddle (default: 15.0)
            speed: Movement speed of the paddle (default: 8.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: int) -> None:
        """
        Move the paddle horizontally based on the given direction.
        
        Args:
            direction: Movement direction (-1 for left, 1 for right, 0 for no movement)
        """
        self.x += self.speed * direction

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the paddle.
        
        Returns:
            A tuple representing the paddle's rectangle (x, y, width, height)
        """
        return (self.x, self.y, self.width, self.height)

    def set_bounds(self, min_x: float, max_x: float) -> None:
        """
        Set the horizontal movement bounds for the paddle.
        
        Args:
            min_x: Minimum x-coordinate the paddle can reach
            max_x: Maximum x-coordinate the paddle can reach
        """
        self.min_x = min_x
        self.max_x = max_x

    def constrain_to_bounds(self) -> None:
        """
        Constrain the paddle's position to its allowed horizontal bounds.
        """
        if self.x < self.min_x:
            self.x = self.min_x
        elif self.x > self.max_x:
            self.x = self.max_x