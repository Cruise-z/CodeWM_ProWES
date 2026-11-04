"""
Brick entity for the brick breaker game.

This module defines the Brick class which represents the bricks in the game
that the player breaks with the ball.
"""

from typing import Tuple


class Brick:
    """Represents a brick in the brick breaker game."""

    def __init__(self, x: float, y: float, width: float, height: float) -> None:
        """
        Initialize a new Brick instance.

        Args:
            x: The x-coordinate of the brick's top-left corner.
            y: The y-coordinate of the brick's top-left corner.
            width: The width of the brick.
            height: The height of the brick.
        """
        self.x: float = x
        self.y: float = y
        self.width: float = width
        self.height: float = height
        self.alive: bool = True
        self.color: Tuple[int, int, int] = (255, 0, 0)  # Default red color

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.
        
        Once destroyed, the brick will no longer be visible or interactive.
        """
        self.alive = False

    def get_bounds(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding box of the brick.

        Returns:
            A tuple representing (x, y, width, height) of the brick.
        """
        return (self.x, self.y, self.width, self.height)