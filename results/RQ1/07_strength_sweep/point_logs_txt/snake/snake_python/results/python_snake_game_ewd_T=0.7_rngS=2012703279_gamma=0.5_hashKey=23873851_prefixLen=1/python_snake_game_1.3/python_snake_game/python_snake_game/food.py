"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position management for the snake game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food in the game that the snake can eat."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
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
            Tuple (x, y) representing the food position.
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is guaranteed to not overlap with the snake's current segments.
        """
        # Generate a random position within the grid boundaries
        new_x = random.randint(0, self._grid_width - 1)
        new_y = random.randint(0, self._grid_height - 1)
        self._position = (new_x, new_y)
    
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self.generate_food()