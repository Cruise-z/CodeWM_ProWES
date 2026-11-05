"""Ball entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Ball:
    """Represents the ball in the Brick Breaker game.
    
    Attributes:
        rect (pygame.Rect): The rectangle representing the ball's position and size.
        speed_x (int): The horizontal speed of the ball.
        speed_y (int): The vertical speed of the ball.
    """

    def __init__(self, x: int, y: int, radius: int = 10, speed_x: int = 5, speed_y: int = -5) -> None:
        """Initialize a new ball.
        
        Args:
            x (int): The initial x-coordinate of the ball.
            y (int): The initial y-coordinate of the ball.
            radius (int): The radius of the ball.
            speed_x (int): The initial horizontal speed of the ball.
            speed_y (int): The initial vertical speed of the ball.
        """
        self.rect = pygame.Rect(x, y, radius * 2, radius * 2)
        self.speed_x = speed_x
        self.speed_y = speed_y

    def move(self) -> None:
        """Move the ball by its current speed."""
        self.rect.x += self.speed_x
        self.rect.y += self.speed_y

    def bounce(self, horizontal: bool = False, vertical: bool = False) -> None:
        """Change the ball's direction based on collision.
        
        Args:
            horizontal (bool): If True, reverse the horizontal direction.
            vertical (bool): If True, reverse the vertical direction.
        """
        if horizontal:
            self.speed_x = -self.speed_x
        if vertical:
            self.speed_y = -self.speed_y