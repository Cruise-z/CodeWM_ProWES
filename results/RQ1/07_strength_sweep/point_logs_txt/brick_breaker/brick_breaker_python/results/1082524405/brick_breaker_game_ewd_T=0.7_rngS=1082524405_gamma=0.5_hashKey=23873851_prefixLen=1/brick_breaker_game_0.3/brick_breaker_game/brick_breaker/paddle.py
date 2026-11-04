"""
Paddle entity for the Brick Breaker game.

This module defines the Paddle class which handles the paddle's movement,
bounds checking, and position tracking within the game.
"""

from typing import Tuple


class Paddle:
    """
    Represents the paddle in the Brick Breaker game.

    The paddle is controlled by the player and can move horizontally
    within the game boundaries.
    """

    def __init__(self, x: float, y: float, width: float, height: float, speed: float = 8.0):
        """
        Initialize a new Paddle instance.

        Args:
            x (float): Initial x-coordinate of the paddle's top-left corner.
            y (float): Initial y-coordinate of the paddle's top-left corner.
            width (float): Width of the paddle.
            height (float): Height of the paddle.
            speed (float): Speed at which the paddle moves. Defaults to 8.0.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, screen_width: float) -> None:
        """
        Move the paddle horizontally within the screen boundaries.

        Args:
            direction (str): Direction to move ('left' or 'right').
            screen_width (float): Width of the game screen.
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed

        # Ensure paddle stays within screen bounds
        if self.x < 0:
            self.x = 0
        if self.x + self.width > screen_width:
            self.x = screen_width - self.width

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the paddle's rectangle representation.

        Returns:
            Tuple[float, float, float, float]: A tuple representing
            (x, y, width, height) of the paddle.
        """
        return (self.x, self.y, self.width, self.height)