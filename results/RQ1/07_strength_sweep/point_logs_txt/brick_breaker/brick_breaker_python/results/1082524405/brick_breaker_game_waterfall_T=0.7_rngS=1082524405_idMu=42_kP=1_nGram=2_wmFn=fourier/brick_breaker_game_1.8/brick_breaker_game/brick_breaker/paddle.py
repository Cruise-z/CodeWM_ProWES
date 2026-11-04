"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

from typing import Optional


class Paddle:
    """
    Represents a paddle in the brick breaker game.
    
    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float = 350.0, y: float = 550.0, width: float = 100.0, height: float = 10.0) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: Initial x coordinate of the paddle's top-left corner
            y: Initial y coordinate of the paddle's top-left corner
            width: Width of the paddle
            height: Height of the paddle
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 8.0
        self.min_x: Optional[float] = None
        self.max_x: Optional[float] = None

    def set_boundaries(self, min_x: float, max_x: float) -> None:
        """
        Set the horizontal boundaries for the paddle movement.
        
        Args:
            min_x: Minimum x coordinate allowed for the paddle
            max_x: Maximum x coordinate allowed for the paddle
        """
        self.min_x = min_x
        self.max_x = max_x

    def move_left(self) -> None:
        """
        Move the paddle to the left.
        
        Respects the left boundary constraint.
        """
        if self.min_x is not None:
            self.x = max(self.x - self.speed, self.min_x)
        else:
            self.x -= self.speed

    def move_right(self) -> None:
        """
        Move the paddle to the right.
        
        Respects the right boundary constraint.
        """
        if self.max_x is not None:
            self.x = min(self.x + self.speed, self.max_x)
        else:
            self.x += self.speed