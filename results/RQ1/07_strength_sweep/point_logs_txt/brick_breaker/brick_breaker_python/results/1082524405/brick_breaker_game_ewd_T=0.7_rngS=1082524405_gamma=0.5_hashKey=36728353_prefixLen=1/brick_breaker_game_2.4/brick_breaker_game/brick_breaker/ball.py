"""Ball entity for the brick breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the ball's center.
        y (float): The y-coordinate of the ball's center.
        radius (float): The radius of the ball.
        dx (float): The velocity of the ball in the x-direction.
        dy (float): The velocity of the ball in the y-direction.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0, dx: float = 0.0, dy: float = 0.0):
        """Initialize a new ball.
        
        Args:
            x (float): The initial x-coordinate of the ball's center.
            y (float): The initial y-coordinate of the ball's center.
            radius (float): The radius of the ball. Defaults to 10.0.
            dx (float): The initial velocity in the x-direction. Defaults to 0.0.
            dy (float): The initial velocity in the y-direction. Defaults to 0.0.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = dx
        self.dy = dy

    def move(self) -> None:
        """Move the ball by its velocity."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, direction: str) -> None:
        """Bounce the ball off a surface.
        
        Args:
            direction (str): The direction to bounce. Can be 'horizontal', 'vertical',
                           or 'both'.
        """
        if direction == 'horizontal':
            self.dx = -self.dx
        elif direction == 'vertical':
            self.dy = -self.dy
        elif direction == 'both':
            self.dx = -self.dx
            self.dy = -self.dy