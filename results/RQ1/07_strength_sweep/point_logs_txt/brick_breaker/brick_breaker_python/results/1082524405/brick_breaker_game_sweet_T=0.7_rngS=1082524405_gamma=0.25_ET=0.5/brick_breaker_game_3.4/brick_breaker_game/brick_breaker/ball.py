"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
bounce behavior, and position tracking.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the Brick Breaker game.
    
    The ball moves around the screen and bounces off surfaces.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0) -> None:
        """
        Initialize a new Ball instance.
        
        Args:
            x: Initial x-coordinate of the ball center
            y: Initial y-coordinate of the ball center
            radius: Radius of the ball (default: 10.0)
        """
        self.x: float = x
        self.y: float = y
        self.radius: float = radius
        self.vx: float = 0.0
        self.vy: float = 0.0

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        
        This method should be called each frame to move the ball.
        """
        self.x += self.vx
        self.y += self.vy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse the horizontal velocity
            vertical: If True, reverse the vertical velocity
        """
        if horizontal:
            self.vx = -self.vx
        if vertical:
            self.vy = -self.vy