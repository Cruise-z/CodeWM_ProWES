"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking within the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game that the snake can eat."""

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: A tuple (width, height) representing the game grid dimensions.
                       Defaults to a 20x20 grid.
        """
        self._grid_width, self._grid_height = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple[int, int]: The (x, y) coordinates of the food position.
        """
        return self._position

    def generate_food(self) -> None:
        """
        Generate a new random position for the food within the grid boundaries.
        """
        # Generate random x and y coordinates within the grid
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)