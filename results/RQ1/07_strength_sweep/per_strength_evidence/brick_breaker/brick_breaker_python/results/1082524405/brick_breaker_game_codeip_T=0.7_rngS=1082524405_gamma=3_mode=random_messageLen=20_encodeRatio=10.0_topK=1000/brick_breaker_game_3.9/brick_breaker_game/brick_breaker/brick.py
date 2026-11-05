"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game.
    
    Attributes:
        rect (pygame.Rect): The rectangle representing the brick's position and size.
        color (Tuple[int, int, int]): The RGB color of the brick.
        destroyed (bool): Whether the brick has been destroyed.
    """

    def __init__(self, x: int, y: int, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """Initialize a new brick.
        
        Args:
            x (int): The initial x-coordinate of the brick.
            y (int): The initial y-coordinate of the brick.
            width (int): The width of the brick.
            height (int): The height of the brick.
            color (Tuple[int, int, int]): The RGB color of the brick.
        """
        self.rect = pygame.Rect(x, y, width, height)
        self.color = color
        self.destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.destroyed = True