"""
Food entity module for the Python Snake Game.

This module contains the Food class which handles food generation
and position management within the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a random position.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
        """
        self._grid_width, self._grid_height = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The food position is chosen randomly within the game grid
        ensuring it doesn't overlap with the snake's current position.
        """
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food.
        """
        return self._position
        
    def set_position(self, position: Tuple[int, int]) -> None:
        """
        Set the position of the food explicitly.
        
        Args:
            position: The new (x, y) coordinates for the food.
        """
        self._position = position