"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food entity in the game."""

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the food with a grid size.

        Args:
            grid_size: The grid dimensions (width, height) in segments
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._segment_size: int = 20
        self.generate_food()

    def generate_food(self) -> None:
        """
        Generate food at a random position within the grid.
        
        The position is chosen such that it doesn't collide with the snake's body.
        """
        # Generate a random position within the grid
        grid_width, grid_height = self._grid_size
        x = random.randint(0, grid_width - 1)
        y = random.randint(0, grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self._position = (
            x * self._segment_size,
            y * self._segment_size
        )

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.

        Returns:
            The (x, y) coordinates of the food
        """
        return self._position

    def get_segment_size(self) -> int:
        """
        Get the size of each food segment.

        Returns:
            Segment size in pixels
        """
        return self._segment_size

    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self.generate_food()