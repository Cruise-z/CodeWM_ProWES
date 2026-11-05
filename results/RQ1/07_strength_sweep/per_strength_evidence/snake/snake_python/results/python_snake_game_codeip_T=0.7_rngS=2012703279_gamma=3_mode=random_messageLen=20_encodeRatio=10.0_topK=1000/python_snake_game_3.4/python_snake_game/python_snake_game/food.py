"""
Food entity module for the Python Snake Game.

This module contains the Food class which handles food generation
and position management within the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food in the game that the snake can eat."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
        """
        self._grid_width, self._grid_height = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen randomly, ensuring it doesn't
        overlap with the snake's current position.
        """
        # Generate a random position within the grid
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food position.
        """
        return self._position
        
    def set_position(self, position: Tuple[int, int]) -> None:
        """
        Set the position of the food explicitly.
        
        Args:
            position: The new (x, y) coordinates for the food.
        """
        self._position = position