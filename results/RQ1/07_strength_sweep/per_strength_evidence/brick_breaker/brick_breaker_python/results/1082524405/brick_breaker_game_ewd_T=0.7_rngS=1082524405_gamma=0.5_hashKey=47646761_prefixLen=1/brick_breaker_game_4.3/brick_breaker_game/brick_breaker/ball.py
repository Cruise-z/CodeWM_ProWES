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
        self.x: float = x
        self.y: float = y
        self.radius: float = radius
        self.dx: float = 5.0  # Horizontal velocity
        self.dy: float = -5.0  # Vertical velocity (negative means upward)

    def move(self) -> None:
        """
        Move the ball by its velocity vector.
        
        Updates the ball's position based on its current velocity.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the collision surface.
        
        Args:
            direction: String indicating which surface was hit ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.dx = -self.dx
        elif direction == 'vertical':
            self.dy = -self.dy