"""Ball entity for the brick breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the ball's center.
        y (float): The y-coordinate of the ball's center.
        radius (float): The radius of the ball.
        dx (float): The horizontal velocity of the ball.
        dy (float): The vertical velocity of the ball.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0):
        """Initialize a new ball.
        
        Args:
            x (float): The initial x-coordinate of the ball's center.
            y (float): The initial y-coordinate of the ball's center.
            radius (float): The radius of the ball. Defaults to 10.0.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = 0.0
        self.dy = 0.0

    def move(self) -> None:
        """Move the ball by its velocity."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse the horizontal velocity.
            vertical (bool): If True, reverse the vertical velocity.
        """
        if horizontal:
            self.dx = -self.dx
        if vertical:
            self.dy = -self.dy

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the ball.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the ball's center.
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the ball.
        
        Args:
            x (float): The new x-coordinate.
            y (float): The new y-coordinate.
        """
        self.x = x
        self.y = y

    def set_velocity(self, dx: float, dy: float) -> None:
        """Set the velocity of the ball.
        
        Args:
            dx (float): The new horizontal velocity.
            dy (float): The new vertical velocity.
        """
        self.dx = dx
        self.dy = dy

    def get_velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the ball.
        
        Returns:
            Tuple[float, float]: The (dx, dy) velocity components.
        """
        return (self.dx, self.dy)