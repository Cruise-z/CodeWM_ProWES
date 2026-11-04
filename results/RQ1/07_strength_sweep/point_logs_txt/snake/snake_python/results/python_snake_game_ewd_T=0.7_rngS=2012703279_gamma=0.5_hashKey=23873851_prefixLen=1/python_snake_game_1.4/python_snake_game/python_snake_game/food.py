"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position management.
"""

import random
from typing import Tuple


class Food:
    """Represents the food in the game."""
    
    def __init__(self, grid_width: int, grid_height: int, seed: int = None):
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            seed: Random seed for reproducible food placement.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._random_generator = random.Random(seed)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position.
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        """
        x = self._random_generator.randint(0, self._grid_width - 1)
        y = self._random_generator.randint(0, self._grid_height - 1)
        self._position = (x, y)
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        """
        self._generate_food()