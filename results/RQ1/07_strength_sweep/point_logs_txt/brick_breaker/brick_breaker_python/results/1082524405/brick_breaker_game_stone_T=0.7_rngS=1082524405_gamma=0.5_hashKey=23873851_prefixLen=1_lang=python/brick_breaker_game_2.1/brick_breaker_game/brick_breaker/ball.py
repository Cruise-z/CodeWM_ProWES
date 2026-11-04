"""Ball entity for the Brick Breaker game."""

from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game.
    
    Attributes:
        x (float): The x-coordinate of the ball's center.
        y (float): The y-coordinate of the ball's center.
        dx (float): The horizontal velocity of the ball.
        dy (float): The vertical velocity of the ball.
        radius (float): The radius of the ball.
    """

    def __init__(self, x: float, y: float, dx: float, dy: float, radius: float = 10.0) -> None:
        """Initialize a new Ball instance.
        
        Args:
            x (float): The initial x-coordinate of the ball's center.
            y (float): The initial y-coordinate of the ball's center.
            dx (float): The initial horizontal velocity of the ball.
            dy (float): The initial vertical velocity of the ball.
            radius (float): The radius of the ball. Defaults to 10.0.
        """
        self.x = x
        self.y = y
        self.dx = dx
        self.dy = dy
        self.radius = radius

    def move(self) -> None:
        """Move the ball by its velocity vectors."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Reverse the ball's velocity in specified directions.
        
        Args:
            horizontal (bool): If True, reverse the horizontal velocity (dx).
            vertical (bool): If True, reverse the vertical velocity (dy).
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy