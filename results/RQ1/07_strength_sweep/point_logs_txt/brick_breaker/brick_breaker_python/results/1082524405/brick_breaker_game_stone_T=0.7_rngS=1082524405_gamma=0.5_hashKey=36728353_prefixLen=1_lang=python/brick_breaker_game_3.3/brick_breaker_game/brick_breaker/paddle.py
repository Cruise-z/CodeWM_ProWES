"""Paddle entity for the brick breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 7.0):
        """Initialize the paddle with position, dimensions, and speed.

        Args:
            x: Initial x coordinate of the paddle
            y: Initial y coordinate of the paddle
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 10.0)
            speed: Movement speed of the paddle (default: 7.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, screen_width: int) -> None:
        """Move the paddle horizontally within screen bounds.

        Args:
            direction: Movement direction ('left' or 'right')
            screen_width: Width of the game screen
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
        else:
            raise ValueError("Direction must be 'left' or 'right'")

        # Keep paddle within screen bounds
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the paddle.

        Returns:
            Tuple of (x, y) coordinates
        """
        return (self.x, self.y)

    def get_bounding_box(self) -> Tuple[float, float, float, float]:
        """Get the bounding box of the paddle.

        Returns:
            Tuple of (left, top, right, bottom) coordinates
        """
        left = self.x
        top = self.y
        right = self.x + self.width
        bottom = self.y + self.height
        return (left, top, right, bottom)