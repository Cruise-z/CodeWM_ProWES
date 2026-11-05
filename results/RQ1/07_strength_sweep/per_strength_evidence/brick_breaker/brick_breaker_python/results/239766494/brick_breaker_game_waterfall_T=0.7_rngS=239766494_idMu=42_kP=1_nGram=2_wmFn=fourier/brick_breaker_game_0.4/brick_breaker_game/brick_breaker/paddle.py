"""Paddle entity for the brick breaker game."""

from typing import Optional


class Paddle:
    """Represents the paddle in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the paddle's center.
        y (float): The y-coordinate of the paddle's center.
        width (float): The width of the paddle.
        height (float): The height of the paddle.
        speed (float): The speed at which the paddle moves.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 5.0):
        """Initialize a new paddle.
        
        Args:
            x (float): The initial x-coordinate of the paddle's center.
            y (float): The initial y-coordinate of the paddle's center.
            width (float): The width of the paddle. Defaults to 80.0.
            height (float): The height of the paddle. Defaults to 10.0.
            speed (float): The speed at which the paddle moves. Defaults to 5.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move_left(self) -> None:
        """Move the paddle to the left."""
        self.x -= self.speed

    def move_right(self) -> None:
        """Move the paddle to the right."""
        self.x += self.speed

    def get_position(self) -> tuple[float, float]:
        """Get the current position of the paddle.
        
        Returns:
            tuple[float, float]: The (x, y) coordinates of the paddle's center.
        """
        return (self.x, self.y)

    def set_position(self, x: float, y: float) -> None:
        """Set the position of the paddle.
        
        Args:
            x (float): The new x-coordinate.
            y (float): The new y-coordinate.
        """
        self.x = x
        self.y = y

    def get_bounds(self) -> tuple[float, float, float, float]:
        """Get the bounding box of the paddle.
        
        Returns:
            tuple[float, float, float, float]: The (left, top, right, bottom) coordinates.
        """
        left = self.x - self.width / 2
        top = self.y - self.height / 2
        right = self.x + self.width / 2
        bottom = self.y + self.height / 2
        return (left, top, right, bottom)