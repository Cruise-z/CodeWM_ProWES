"""Brick entity for the brick breaker game."""

import pygame


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: int = 75, height: int = 20) -> None:
        """Initialize the brick with position and dimensions.
        
        Args:
            x: Initial x coordinate of the brick.
            y: Initial y coordinate of the brick.
            width: Width of the brick.
            height: Height of the brick.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.exists = True

    def destroy(self) -> None:
        """Mark the brick as destroyed."""
        self.exists = False

    def get_rect(self) -> pygame.Rect:
        """Get the pygame rectangle representation of the brick.
        
        Returns:
            A pygame.Rect object representing the brick's position and size.
        """
        return pygame.Rect(self.x, self.y, self.width, self.height)