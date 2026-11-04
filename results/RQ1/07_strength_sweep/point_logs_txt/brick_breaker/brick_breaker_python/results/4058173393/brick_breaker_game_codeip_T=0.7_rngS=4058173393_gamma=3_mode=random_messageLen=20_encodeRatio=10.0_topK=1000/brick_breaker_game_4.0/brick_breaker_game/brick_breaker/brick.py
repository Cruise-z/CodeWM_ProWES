"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game."""

    def __init__(self, x: int, y: int, width: int = 75, height: int = 20, health: int = 1):
        """Initialize the brick.

        Args:
            x: Initial x coordinate of the brick's top-left corner.
            y: Initial y coordinate of the brick's top-left corner.
            width: Width of the brick (default: 75).
            height: Height of the brick (default: 20).
            health: Health points of the brick (default: 1).
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.health = health
        self.rect = pygame.Rect(x, y, width, height)
        self.color = (255, 0, 0)  # Default color: red

    def destroy(self) -> bool:
        """Destroy the brick by reducing its health.

        Returns:
            bool: True if the brick is destroyed (health <= 0), False otherwise.
        """
        self.health -= 1
        if self.health <= 0:
            self.rect = pygame.Rect(0, 0, 0, 0)  # Mark as destroyed
            return True
        return False

    def is_destroyed(self) -> bool:
        """Check if the brick is destroyed.

        Returns:
            bool: True if the brick is destroyed, False otherwise.
        """
        return self.health <= 0

    def set_position(self, x: int, y: int) -> None:
        """Set the brick's position.

        Args:
            x: New x coordinate of the brick's top-left corner.
            y: New y coordinate of the brick's top-left corner.
        """
        self.x = x
        self.y = y
        self.rect.x = x
        self.rect.y = y

    def get_bounds(self) -> Tuple[int, int, int, int]:
        """Get the brick's bounding box coordinates.

        Returns:
            A tuple containing (left, top, right, bottom) coordinates.
        """
        return (self.rect.left, self.rect.top, self.rect.right, self.rect.bottom)