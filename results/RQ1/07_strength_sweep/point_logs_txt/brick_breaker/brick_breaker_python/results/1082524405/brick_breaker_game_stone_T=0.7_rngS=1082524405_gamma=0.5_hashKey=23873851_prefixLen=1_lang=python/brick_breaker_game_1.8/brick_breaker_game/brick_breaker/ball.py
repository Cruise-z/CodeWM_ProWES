"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which represents the ball in the game,
including its position, velocity, and movement behavior.
"""

from typing import Tuple


class Ball:
    """
    Represents the ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces according to
    physics rules. It has position, velocity, and size properties.
    """

    def __init__(self, x: float, y: float, radius: int = 10) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10)
        """
        self.x: float = x
        self.y: float = y
        self.radius: int = radius
        self.dx: float = 3.0  # Horizontal velocity
        self.dy: float = -3.0  # Vertical velocity (negative means up)

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method moves the ball by adding its velocity components to its
        current position.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, direction: str) -> None:
        """
        Change the ball's direction based on the surface it hit.
        
        Args:
            direction: String indicating which surface was hit ('horizontal' or 'vertical')
        """
        if direction == 'horizontal':
            self.dx = -self.dx
        elif direction == 'vertical':
            self.dy = -self.dy