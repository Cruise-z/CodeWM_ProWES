"""
Ball entity for the Brick Breaker game.

This module defines the Ball class which handles the ball's movement,
position, and bouncing behavior within the game.
"""

import pygame


class Ball:
    """Represents the ball in the Brick Breaker game."""

    def __init__(self, x: float, y: float, dx: float, dy: float) -> None:
        """
        Initialize a new Ball instance.

        Args:
            x: Initial x-coordinate of the ball
            y: Initial y-coordinate of the ball
            dx: Horizontal velocity of the ball
            dy: Vertical velocity of the ball
        """
        self.x = x
        self.y = y
        self.dx = dx
        self.dy = dy
        self.radius = 10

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
            horizontal: If True, reverse the horizontal velocity (dx)
            vertical: If True, reverse the vertical velocity (dy)
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy

    def get_rect(self) -> pygame.Rect:
        """
        Get the rectangular area of the ball.

        Returns:
            A pygame.Rect representing the ball's current position and size
        """
        return pygame.Rect(
            int(self.x - self.radius),
            int(self.y - self.radius),
            int(self.radius * 2),
            int(self.radius * 2)
        )