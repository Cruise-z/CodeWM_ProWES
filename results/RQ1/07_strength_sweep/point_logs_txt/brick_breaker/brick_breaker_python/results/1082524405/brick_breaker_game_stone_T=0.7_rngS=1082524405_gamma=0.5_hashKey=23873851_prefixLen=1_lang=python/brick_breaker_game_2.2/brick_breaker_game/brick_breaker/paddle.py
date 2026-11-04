"""Paddle entity for the Brick Breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game.
    
    Attributes:
        x (float): The x-coordinate of the paddle's top-left corner.
        y (float): The y-coordinate of the paddle's top-left corner.
        width (float): The width of the paddle.
        height (float): The height of the paddle.
        speed (float): The speed at which the paddle moves.
    """

    def __init__(self, x: float, y: float, width: float, height: float, speed: float = 8.0) -> None:
        """Initialize a new Paddle instance.
        
        Args:
            x (float): The initial x-coordinate of the paddle's top-left corner.
            y (float): The initial y-coordinate of the paddle's top-left corner.
            width (float): The width of the paddle.
            height (float): The height of the paddle.
            speed (float): The speed at which the paddle moves. Defaults to 8.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: float) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction (float): The direction to move the paddle. 
                               Positive values move right, negative values move left.
        """
        self.x += direction * self.speed

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """Get the bounding box coordinates of the paddle.
        
        Returns:
            Tuple[float, float, float, float]: A tuple containing (x, y, width, height)
                                               representing the paddle's bounds.
        """
        return (self.x, self.y, self.width, self.height)