"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents a paddle in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the paddle's top-left corner.
        y (float): The y-coordinate of the paddle's top-left corner.
        width (float): The width of the paddle.
        height (float): The height of the paddle.
        speed (float): The speed at which the paddle moves.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 5.0):
        """Initialize a new paddle.
        
        Args:
            x (float): The initial x-coordinate of the paddle's top-left corner.
            y (float): The initial y-coordinate of the paddle's top-left corner.
            width (float): The width of the paddle. Defaults to 80.0.
            height (float): The height of the paddle. Defaults to 10.0.
            speed (float): The speed at which the paddle moves. Defaults to 5.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: int) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction (int): The direction to move the paddle.
                           -1 for left, 1 for right, 0 for no movement.
        """
        self.x += self.speed * direction

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.
        
        Returns:
            Tuple[float, float]: The (x, y) coordinates of the paddle's top-left corner.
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

    def get_dimensions(self) -> Tuple[float, float]:
        """Get the dimensions of the paddle.
        
        Returns:
            Tuple[float, float]: The (width, height) of the paddle.
        """
        return (self.width, self.height)

    def set_dimensions(self, width: float, height: float) -> None:
        """Set the dimensions of the paddle.
        
        Args:
            width (float): The new width of the paddle.
            height (float): The new height of the paddle.
        """
        self.width = width
        self.height = height

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the paddle.
        
        Returns:
            Tuple[float, float, float, float]: The (left, top, right, bottom) coordinates
                                               of the paddle's bounding box.
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)