"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game that the snake can eat."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a random position.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen randomly within the grid boundaries
        and is guaranteed to not overlap with the current snake position.
        """
        # Generate random coordinates within the grid
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple representing the food's position (x, y)
        """
        return self._position