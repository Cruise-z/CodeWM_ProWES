"""
Food entity implementation for the snake game.

This module contains the Food class which handles food generation
and position tracking.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the snake game.
    
    The food is represented as a single coordinate on the game grid.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with a random position within the grid.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = (0, 0)
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple of (x, y) coordinates representing the food position.
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        """
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)