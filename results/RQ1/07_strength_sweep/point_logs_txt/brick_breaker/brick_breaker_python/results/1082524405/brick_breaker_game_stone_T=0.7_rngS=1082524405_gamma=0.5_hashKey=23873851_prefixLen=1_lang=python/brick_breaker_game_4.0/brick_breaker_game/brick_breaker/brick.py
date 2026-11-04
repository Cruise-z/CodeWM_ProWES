"""Brick entity for the Brick Breaker game."""

import pygame
from typing import Tuple


class Brick:
    """Represents a brick in the Brick Breaker game.
    
    Bricks can be destroyed when hit by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float = 75.0, 
                 height: float = 20.0, color: Tuple[int, int, int] = (255, 255, 255)) -> None:
        """Initialize the brick with position, size, and color.
        
        Args:
            x: X-coordinate of the brick's top-left corner
            y: Y-coordinate of the brick's top-left corner
            width: Width of the brick (default: 75.0)
            height: Height of the brick (default: 20.0)
            color: RGB color tuple for the brick (default: white)
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.color = color
        self.destroyed = False
        
        # Bounding rectangle for collision detection
        self.rect = pygame.Rect(x, y, width, height)

    def destroy(self) -> None:
        """Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be rendered or participate in collisions.
        """
        self.destroyed = True

    def is_destroyed(self) -> bool:
        """Check if the brick has been destroyed.
        
        Returns:
            True if the brick is destroyed, False otherwise
        """
        return self.destroyed

    def get_rect(self) -> pygame.Rect:
        """Get the brick's bounding rectangle.
        
        Returns:
            A pygame.Rect representing the brick's boundaries
        """
        return self.rect

    def get_position(self) -> Tuple[float, float]:
        """Get the current position of the brick.
        
        Returns:
            A tuple containing (x, y) coordinates of the brick's top-left corner
        """
        return (self.x, self.y)