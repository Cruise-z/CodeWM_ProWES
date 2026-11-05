"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces
    including the paddle, bricks, and walls.
    """

    def __init__(self, x: float, y: float, radius: int = 10) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.x_speed = 3.0
        self.y_speed = -3.0

    def move(self) -> None:
        """
        Move the ball according to its current speed.
        
        Updates the ball's position based on its x and y speeds.
        """
        self.x += self.x_speed
        self.y += self.y_speed

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal (x) speed
            vertical: If True, reverse the vertical (y) speed
        """
        if horizontal:
            self.x_speed = -self.x_speed
        if vertical:
            self.y_speed = -self.y_speed