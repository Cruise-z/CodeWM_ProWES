"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game.
    
    Attributes:
        x (float): The x-coordinate of the paddle's top-left corner.
        y (float): The y-coordinate of the paddle's top-left corner.
        width (float): The width of the paddle.
        height (float): The height of the paddle.
        speed (float): The speed at which the paddle moves.
    """

    def __init__(self, x: float, y: float, width: float = 100.0, height: float = 15.0, speed: float = 5.0):
        """Initialize a new paddle.
        
        Args:
            x (float): The initial x-coordinate of the paddle's top-left corner.
            y (float): The initial y-coordinate of the paddle's top-left corner.
            width (float): The width of the paddle. Defaults to 100.0.
            height (float): The height of the paddle. Defaults to 15.0.
            speed (float): The speed at which the paddle moves. Defaults to 5.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, screen_width: float) -> None:
        """Move the paddle horizontally within screen bounds.
        
        Args:
            direction (str): The direction to move. Can be 'left' or 'right'.
            screen_width (float): The width of the game screen.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep paddle within screen bounds
        if self.x < 0:
            self.x = 0
        if self.x + self.width > screen_width:
            self.x = screen_width - self.width