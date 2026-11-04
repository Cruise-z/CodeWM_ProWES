"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which represents the ball in the game,
handling its movement and bouncing behavior.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            dx: Horizontal velocity of the ball
            dy: Vertical velocity of the ball
        """
        self.x: float = x
        self.y: float = y
        self.dx: float = dx
        self.dy: float = dy
        self.radius: int = 10

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates according to
        its horizontal (dx) and vertical (dy) velocities.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Reverse the ball's direction based on the bounce parameters.
        
        Args:
            horizontal: If True, reverse the horizontal velocity (dx)
            vertical: If True, reverse the vertical velocity (dy)
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy