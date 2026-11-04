"""
Food entity module for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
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
        self._position: Tuple[int, int] = self._generate_food()
        
    def _generate_food(self) -> Tuple[int, int]:
        """
        Generate a random position for the food within the grid.
        
        Returns:
            Tuple representing the food position (x, y).
        """
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        return (x, y)
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        """
        self._position = self._generate_food()
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple representing the food position (x, y).
        """
        return self._position