"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking within the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food in the game that the snake can eat."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the food with a random position.
        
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
        
    def generate_food(self) -> str:
        """
        Generate new food at a random position on the grid.
        
        Returns:
            str: Generation status message.
        """
        # Generate random x and y coordinates within the grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
        
        return "Food generated successfully"
        
    def reset(self) -> str:
        """
        Reset the food to a new random position.
        
        Returns:
            str: Reset status message.
        """
        return self.generate_food()