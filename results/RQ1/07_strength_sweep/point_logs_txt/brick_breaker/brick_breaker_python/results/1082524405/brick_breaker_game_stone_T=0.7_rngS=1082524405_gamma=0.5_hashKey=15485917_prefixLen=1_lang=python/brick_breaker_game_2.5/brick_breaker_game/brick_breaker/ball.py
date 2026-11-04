"""
Ball entity for the brick breaker game.

This module defines the Ball class which represents the ball in the game,
handling its position, movement, and bouncing behavior.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, the paddle,
    and bricks. It has a position, velocity, and size.
    """

    def __init__(self, x: float, y: float, dx: float, dy: float, radius: int = 10):
        """
        Initialize a new Ball instance.
        
        Args:
            x: The initial x-coordinate of the ball's center.
            y: The initial y-coordinate of the ball's center.
            dx: The horizontal velocity of the ball.
            dy: The vertical velocity of the ball.
            radius: The radius of the ball (default: 10).
        """
        self.x = x
        self.y = y
        self.dx = dx
        self.dy = dy
        self.radius = radius

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding
        the respective velocity values (dx and dy).
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal velocity (dx).
            vertical: If True, reverse the vertical velocity (dy).
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy