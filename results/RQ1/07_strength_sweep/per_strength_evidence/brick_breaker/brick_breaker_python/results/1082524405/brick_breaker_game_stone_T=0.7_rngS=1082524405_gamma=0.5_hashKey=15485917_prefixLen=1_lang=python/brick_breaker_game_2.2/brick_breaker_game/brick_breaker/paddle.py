"""
Paddle entity for the brick breaker game.

This module defines the Paddle class which handles the paddle's movement
and boundary constraints within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents a paddle in the brick breaker game.
    
    The paddle is controlled by the player and moves horizontally
    to prevent the ball from falling below it. It has a position,
    size, and movement boundaries.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 15.0) -> None:
        """
        Initialize a new paddle.
        
        Args:
            x: The initial x-coordinate of the paddle's top-left corner.
            y: The initial y-coordinate of the paddle's top-left corner.
            width: The width of the paddle (default: 100.0).
            height: The height of the paddle (default: 15.0).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 5.0

    def move_left(self) -> None:
        """
        Move the paddle to the left.
        
        This method decreases the paddle's x-coordinate by its speed,
        ensuring it doesn't move outside the left boundary of the screen.
        """
        self.x -= self.speed

    def move_right(self) -> None:
        """
        Move the paddle to the right.
        
        This method increases the paddle's x-coordinate by its speed,
        ensuring it doesn't move outside the right boundary of the screen.
        """
        self.x += self.speed

    def keep_in_bounds(self, screen_width: float) -> None:
        """
        Keep the paddle within the horizontal boundaries of the screen.
        
        Args:
            screen_width: The width of the game screen.
        """
        # Prevent paddle from going off the left side
        if self.x < 0:
            self.x = 0
        # Prevent paddle from going off the right side
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width