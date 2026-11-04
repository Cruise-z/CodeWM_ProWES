"""
Ball entity for the brick breaker game.

This module defines the Ball class which represents the ball in the game.
The ball moves around the screen and bounces off surfaces.
"""

from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game."""

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """
        Initialize a new Ball instance.

        Args:
            x: The initial x-coordinate of the ball.
            y: The initial y-coordinate of the ball.
            dx: The horizontal velocity of the ball.
            dy: The vertical velocity of the ball.
        """
        self.x: float = x
        self.y: float = y
        self.dx: float = dx
        self.dy: float = dy
        self.radius: int = 10

    def move(self) -> None:
        """
        Update the ball's position based on its velocity.
        """
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """
        Change the ball's direction based on collision.

        Args:
            horizontal: If True, reverse the horizontal velocity.
            vertical: If True, reverse the vertical velocity.
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy