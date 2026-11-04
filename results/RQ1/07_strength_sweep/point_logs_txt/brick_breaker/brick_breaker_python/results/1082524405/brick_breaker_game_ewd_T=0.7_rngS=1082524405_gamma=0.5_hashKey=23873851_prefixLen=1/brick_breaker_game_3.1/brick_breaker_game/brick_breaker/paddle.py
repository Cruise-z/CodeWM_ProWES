"""Paddle entity for the Brick Breaker game."""

from typing import Tuple


class Paddle:
    """Represents the paddle in the Brick Breaker game."""

    def __init__(self, x: float, y: float, width: int = 80, height: int = 10):
        """Initialize the paddle with position and size.

        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80)
            height: Height of the paddle (default: 10)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = 5.0

    def move(self, direction: str, screen_width: int) -> None:
        """Move the paddle horizontally within screen bounds.

        Args:
            direction: Movement direction ('left' or 'right')
            screen_width: Width of the game screen for boundary checking
        """
        if direction == 'left':
            self.x -= self.speed
        elif direction == 'right':
            self.x += self.speed
            
        # Keep paddle within screen bounds
        if self.x < 0:
            self.x = 0
        elif self.x + self.width > screen_width:
            self.x = screen_width - self.width

    def get_rect(self) -> Tuple[float, float, float, float]:
        """Get the bounding rectangle of the paddle.

        Returns:
            Tuple of (x, y, width, height) representing the paddle's rectangle
        """
        return (self.x, self.y, self.width, self.height)