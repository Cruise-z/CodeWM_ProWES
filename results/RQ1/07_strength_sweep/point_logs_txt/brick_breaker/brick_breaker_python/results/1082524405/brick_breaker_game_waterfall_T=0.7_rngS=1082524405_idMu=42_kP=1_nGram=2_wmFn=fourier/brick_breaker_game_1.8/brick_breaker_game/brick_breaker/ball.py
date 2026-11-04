"""
Ball entity for the brick breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

from typing import Tuple


class Ball:
    """
    Represents a ball in the brick breaker game.
    
    The ball moves around the screen and bounces off walls, paddle, and bricks.
    """

    def __init__(self, x: float = 400.0, y: float = 300.0, dx: float = 5.0, dy: float = -5.0) -> None:
        """
        Initialize a new ball.
        
        Args:
            x: Initial x coordinate of the ball's center
            y: Initial y coordinate of the ball's center
            dx: Initial horizontal velocity
            dy: Initial vertical velocity
        """
        self.x = x
        self.y = y
        self.dx = dx
        self.dy = dy
        self.radius = 10.0

    def move(self) -> None:
        """
        Move the ball according to its velocity.
        
        Updates the ball's position based on its current velocity.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.
        
        Args:
            horizontal: If True, reverse horizontal velocity
            vertical: If True, reverse vertical velocity
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy