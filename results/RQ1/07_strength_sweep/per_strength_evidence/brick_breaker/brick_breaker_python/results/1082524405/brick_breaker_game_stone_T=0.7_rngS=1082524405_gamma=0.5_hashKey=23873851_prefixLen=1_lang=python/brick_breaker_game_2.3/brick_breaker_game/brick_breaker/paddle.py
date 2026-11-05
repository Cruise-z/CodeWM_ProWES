"""Paddle entity for the Brick Breaker game."""

from typing import Union


class Paddle:
    """Represents the paddle in the Brick Breaker game.
    
    The paddle is controlled by the player and can move horizontally
    to prevent the ball from falling off the screen.
    """

    def __init__(self, x: float, y: float, width: float = 80.0, height: float = 10.0, speed: float = 7.0):
        """Initialize the paddle with starting position and properties.
        
        Args:
            x: Initial x-coordinate of the paddle
            y: Initial y-coordinate of the paddle
            width: Width of the paddle (default: 80.0)
            height: Height of the paddle (default: 10.0)
            speed: Movement speed of the paddle (default: 7.0)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.speed = speed

    def move(self, direction: str, screen_width: float) -> None:
        """Move the paddle horizontally within screen bounds.
        
        Args:
            direction: Direction to move ('left' or 'right')
            screen_width: Width of the game screen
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