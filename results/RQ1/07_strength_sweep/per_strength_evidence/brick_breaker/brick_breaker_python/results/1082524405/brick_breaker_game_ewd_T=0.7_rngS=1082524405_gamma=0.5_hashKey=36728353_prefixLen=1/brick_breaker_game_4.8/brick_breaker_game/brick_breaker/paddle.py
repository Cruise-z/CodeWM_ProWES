"""Paddle entity for the brick breaker game."""

from typing import Optional


class Paddle:
    """Represents the paddle in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the paddle's top-left corner.
        y (float): The y-coordinate of the paddle's top-left corner.
        width (int): The width of the paddle.
        height (int): The height of the paddle.
        speed (int): The speed at which the paddle moves.
    """

    def __init__(self, x: float, y: float, width: int = 100, height: int = 15, speed: int = 8):
        """Initialize a new paddle.
        
        Args:
            x (float): The initial x-coordinate of the paddle's top-left corner.
            y (float): The initial y-coordinate of the paddle's top-left corner.
            width (int): The width of the paddle. Defaults to 100.
            height (int): The height of the paddle. Defaults to 15.
            speed (int): The speed at which the paddle moves. Defaults to 8.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str) -> None:
        """Move the paddle horizontally.
        
        Args:
            direction (str): The direction to move. Can be 'left' or 'right'.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed

    def get_rect(self) -> "Paddle":
        """Get a rectangle representation of the paddle.
        
        Returns:
            Paddle: A new Paddle instance with the same dimensions and position.
        """
        return Paddle(self.x, self.y, self.width, self.height)