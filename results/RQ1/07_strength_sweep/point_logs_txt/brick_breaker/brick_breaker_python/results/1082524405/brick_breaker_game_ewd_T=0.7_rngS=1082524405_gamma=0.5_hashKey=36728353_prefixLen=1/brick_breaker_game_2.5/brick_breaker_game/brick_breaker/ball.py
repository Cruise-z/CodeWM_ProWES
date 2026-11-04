"""Ball entity for the brick breaker game."""

import math
from typing import Tuple


class Ball:
    """Represents a ball in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the ball's center.
        y (float): The y-coordinate of the ball's center.
        radius (float): The radius of the ball.
        dx (float): The velocity of the ball in the x-direction.
        dy (float): The velocity of the ball in the y-direction.
    """

    def __init__(self, x: float, y: float, radius: float = 10.0):
        """Initialize a new ball.
        
        Args:
            x (float): The initial x-coordinate of the ball.
            y (float): The initial y-coordinate of the ball.
            radius (float): The radius of the ball. Defaults to 10.0.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.dx = 0.0
        self.dy = 0.0

    def move(self) -> None:
        """Move the ball based on its velocity."""
        self.x += self.dx
        self.y += self.dy

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Bounce the ball off surfaces.
        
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

    def get_velocity(self) -> Tuple[float, float]:
        """Get the current velocity of the ball.
        
        Returns:
            Tuple[float, float]: The (dx, dy) velocity components.
        """
        return (self.dx, self.dy)

    def set_velocity(self, dx: float, dy: float) -> None:
        """Set the velocity of the ball.
        
        Args:
            dx (float): The new velocity in the x-direction.
            dy (float): The new velocity in the y-direction.
        """
        self.dx = dx
        self.dy = dy

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the ball.
        
        Returns:
            Tuple[float, float, float, float]: The (left, top, right, bottom) coordinates
                                               of the ball's bounding box.
        """
        left = self.x - self.radius
        top = self.y - self.radius
        right = self.x + self.radius
        bottom = self.y + self.radius
        return (left, top, right, bottom)