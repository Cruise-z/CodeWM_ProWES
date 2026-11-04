"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, the paddle,
    and bricks. It has a position, velocity, and size.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: The initial x-coordinate of the ball's center.
            y: The initial y-coordinate of the ball's center.
            radius: The radius of the ball (default: 10.0).
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = 3.0
        self.velocity_y = -3.0

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding
        the current velocity values to them.
        """
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction by reversing velocity components.
        
        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.velocity_x = -self.velocity_x
        if vertical:
            self.velocity_y = -self.velocity_y