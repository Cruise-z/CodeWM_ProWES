"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game grid
    and can be eaten by the snake to grow.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the Food with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple representing the x, y coordinates of the food.
        """
        return self._position

    def _generate_food(self) -> None:
        """
        Generate a new food position at a random location on the grid.
        
        The position is chosen randomly within the bounds of the grid
        and ensures it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segments.
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break