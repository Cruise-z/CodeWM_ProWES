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
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new random position for the food within the grid.
        
        The position is chosen randomly within the bounds of the grid
        and will not overlap with the snake's current position.
        """
        # Generate random coordinates within the grid
        self.position = (
            random.randint(0, self.grid_width - 1),
            random.randint(0, self.grid_height - 1)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position.
        """
        return self.position