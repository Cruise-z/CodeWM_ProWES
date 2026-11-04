"""Brick entity for the brick breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, position: Tuple[float, float], width: int = 80, height: int = 30, 
                 color: Tuple[int, int, int] = (255, 255, 255), points: int = 10):
        """Initialize the brick.
        
        Args:
            position: Position of the brick (x, y).
            width: Width of the brick.
            height: Height of the brick.
            color: RGB color tuple of the brick.
            points: Points awarded when the brick is destroyed.
        """
        self.position = list(position)
        self.width = width
        self.height = height
        self.color = color
        self.points = points
        self.rect = pygame.Rect(
            self.position[0],
            self.position[1],
            self.width,
            self.height
        )
        self.destroyed = False

    def destroy(self) -> bool:
        """Mark the brick as destroyed.
        
        Returns:
            True if the brick was successfully destroyed, False if already destroyed.
        """
        if not self.destroyed:
            self.destroyed = True
            return True
        return False

    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise.
        """
        return self.destroyed

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.
        
        Returns:
            The (x, y) position of the brick.
        """
        return tuple(self.position)

    def set_position(self, position: Tuple[float, float]) -> None:
        """Set the position of the brick.
        
        Args:
            position: The new (x, y) position of the brick.
        """
        self.position[:] = position
        self.rect.x = position[0]
        self.rect.y = position[1]

    def get_points(self) -> int:
        """Get the points awarded for destroying this brick.
        
        Returns:
            The number of points awarded for destroying this brick.
        """
        return self.points