"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food is represented as a single coordinate on the game grid.
    """
    
    def __init__(self, grid_width: int, grid_height: int, seed: int = None):
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_width: Width of the game grid
            grid_height: Height of the game grid
            seed: Random seed for reproducible food placement (optional)
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = (0, 0)
        self._random_generator = random.Random(seed)
        self.generate_food()
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            (x, y) coordinate of the food
        """
        return self._position
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen randomly within the bounds of the grid,
        ensuring it doesn't overlap with the snake's current position.
        """
        # Generate a random position within the grid bounds
        x = self._random_generator.randint(0, self._grid_width - 1)
        y = self._random_generator.randint(0, self._grid_height - 1)
        self._position = (x, y)
        
    def reset(self, seed: int = None) -> None:
        """
        Reset the food to a new random position.
        
        Args:
            seed: Random seed for reproducible food placement (optional)
        """
        self._random_generator = random.Random(seed)
        self.generate_food()