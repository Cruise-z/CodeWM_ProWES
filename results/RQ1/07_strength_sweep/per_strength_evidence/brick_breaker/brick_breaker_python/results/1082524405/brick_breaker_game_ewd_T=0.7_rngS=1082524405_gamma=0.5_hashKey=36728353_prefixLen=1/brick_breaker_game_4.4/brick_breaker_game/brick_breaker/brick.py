"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game.
    
    Attributes:
        x (int): The x-coordinate of the brick's top-left corner.
        y (int): The y-coordinate of the brick's top-left corner.
        width (int): The width of the brick.
        height (int): The height of the brick.
        color (Tuple[int, int, int]): The RGB color of the brick.
        is_destroyed (bool): Whether the brick has been destroyed.
    """

    def __init__(self, x: int, y: int, width: int = 75, height: int = 20, color: Tuple[int, int, int] = (255, 0, 0)):
        """Initialize a new brick.
        
        Args:
            x (int): The initial x-coordinate of the brick's top-left corner.
            y (int): The initial y-coordinate of the brick's top-left corner.
            width (int): The width of the brick. Defaults to 75.
            height (int): The height of the brick. Defaults to 20.
            color (Tuple[int, int, int]): The RGB color of the brick. Defaults to red.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.is_destroyed = False

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.is_destroyed = True

    def get_rect(self) -> pygame.Rect:
        """Get the rectangular area of the brick.
        
        Returns:
            pygame.Rect: The rectangle representing the brick's boundaries.
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)