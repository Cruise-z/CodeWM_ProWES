"""Ball entity for the brick breaker game."""

from typing import Tuple


class Ball:
    """Represents the ball in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the ball's center.
        y (float): The y-coordinate of the ball's center.
        radius (int): The radius of the ball.
        velocity_x (float): The horizontal velocity of the ball.
        velocity_y (float): The vertical velocity of the ball.
    """

    def __init__(self, x: float, y: float, velocity_x: float, velocity_y: float, radius: int = 10):
        """Initialize a new ball.
        
        Args:
            x (float): The initial x-coordinate of the ball's center.
            y (float): The initial y-coordinate of the ball's center.
            velocity_x (float): The initial horizontal velocity of the ball.
            velocity_y (float): The initial vertical velocity of the ball.
            radius (int): The radius of the ball. Defaults to 10.
        """
        self.x = x
        self.y = y
        self.radius = radius
        self.velocity_x = velocity_x
        self.velocity_y = velocity_y

    def move(self) -> None:
        """Move the ball based on its velocity."""
        self.x += self.velocity_x
        self.y += self.velocity_y

    def bounce(self, direction: str) -> None:
        """Bounce the ball off a surface.
        
        Args:
            direction (str): The direction to bounce. Can be 'horizontal' or 'vertical'.
        """
        if direction == 'horizontal':
            self.velocity_x = -self.velocity_x
        elif direction == 'vertical':
            self.velocity_y = -self.velocity_y