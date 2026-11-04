"""
Ball entity for the brick breaker game.

This module defines the Ball class which represents the ball in the game.
The ball handles its own movement and bouncing behavior.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the brick breaker game.
    
    The ball moves around the screen and bounces off surfaces.
    """

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: Initial x coordinate of the ball
            y: Initial y coordinate of the ball
            dx: Horizontal velocity of the ball
            dy: Vertical velocity of the ball
        """
        self.x: float = x
        self.y: float = y
        self.dx: float = dx
        self.dy: float = dy
        self.radius: float = 10.0

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates according to
        its current horizontal and vertical velocities.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy