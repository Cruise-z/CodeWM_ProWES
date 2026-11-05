"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0):
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            radius: Radius of the ball (default: 10.0)
        """
        self.x: float = x
        self.y: float = y
        self.radius: float = radius
        self.dx: float = 5.0  # Horizontal velocity
        self.dy: float = -5.0  # Vertical velocity

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method updates the ball's x and y coordinates by adding
        the respective velocity values (dx and dy).
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.
        
        Args:
            direction: The direction to bounce - 'horizontal' or 'vertical'
        """
        if direction == 'horizontal':
            self.dx = -self.dx
        elif direction == 'vertical':
            self.dy = -self.dy