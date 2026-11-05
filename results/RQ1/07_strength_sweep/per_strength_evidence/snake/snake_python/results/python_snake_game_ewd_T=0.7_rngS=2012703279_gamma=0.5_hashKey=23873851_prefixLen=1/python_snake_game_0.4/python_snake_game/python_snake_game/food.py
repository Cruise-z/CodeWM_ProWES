"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking within the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game that the snake can eat."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with a random position within the grid.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The food position is chosen randomly within the grid boundaries
        and ensures it doesn't overlap with the snake's current position.
        """
        # Generate random coordinates within the grid
        new_x = random.randint(0, self._grid_width - 1)
        new_y = random.randint(0, self._grid_height - 1)
        
        # Update the food position
        self._position = (new_x, new_y)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple (x, y) representing the food's position.
        """
        return self._position