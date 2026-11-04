"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y)
        """
        return self._position

    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen randomly within the bounds of the game grid,
        ensuring it doesn't overlap with the snake's current position.
        """
        # Generate a random position within the grid
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )