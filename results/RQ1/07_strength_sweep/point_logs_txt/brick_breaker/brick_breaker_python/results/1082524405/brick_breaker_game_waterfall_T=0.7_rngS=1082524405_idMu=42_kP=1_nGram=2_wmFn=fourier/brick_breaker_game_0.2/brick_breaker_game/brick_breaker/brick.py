"""
Brick entity for the Brick Breaker game.

This module defines the Brick class which handles the brick's state,
destruction logic, and position tracking within the game.
"""

from typing import Tuple


class Brick:
    """
    Represents a brick in the Brick Breaker game.

    Bricks can be destroyed by the ball and contribute to the player's score.
    """

    def __init__(self, x: float, y: float, width: float, height: float, points: int = 10):
        """
        Initialize a new Brick instance.

        Args:
            x (float): X-coordinate of the brick's top-left corner.
            y (float): Y-coordinate of the brick's top-left corner.
            width (float): Width of the brick.
            height (float): Height of the brick.
            points (int): Points awarded when this brick is destroyed. Defaults to 10.
        """
        self.x = x
        self.y = y
        self.width = width
        self.height = height
        self.points = points
        self.destroyed = False

    def destroy(self) -> None:
        """
        Mark the brick as destroyed.

        Once destroyed, the brick should no longer be rendered or interacted with.
        """
        self.destroyed = True

    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the bounding rectangle of the brick.

        Returns:
            Tuple[float, float, float, float]: A tuple representing
            (x, y, width, height) of the brick's bounding box.
        """
        return (self.x, self.y, self.width, self.height)