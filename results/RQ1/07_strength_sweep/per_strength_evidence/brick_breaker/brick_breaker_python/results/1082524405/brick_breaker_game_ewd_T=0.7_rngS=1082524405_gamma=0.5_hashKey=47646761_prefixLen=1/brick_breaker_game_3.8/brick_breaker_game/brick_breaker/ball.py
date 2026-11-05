"""
Ball module for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: Initial x-coordinate of the ball's center
            y: Initial y-coordinate of the ball's center
            radius: Radius of the ball (default: 10.0)
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = 5.0  # Horizontal velocity
        self.dy = -5.0  # Vertical velocity (negative means upward)

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method modifies the ball's x and y coordinates by adding
        the respective velocity values (dx and dy).
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction upon collision.
        
        Args:
            direction: The axis along which to reverse direction ('x' or 'y')
        """
        if direction == 'x':
            self.dx = -self.dx
        elif direction == 'y':
            self.dy = -self.dy