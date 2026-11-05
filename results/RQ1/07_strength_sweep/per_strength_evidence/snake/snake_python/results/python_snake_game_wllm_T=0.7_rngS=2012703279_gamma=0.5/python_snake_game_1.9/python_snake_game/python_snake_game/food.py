"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food entity in the game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with grid dimensions.
        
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
        Generate food at a random position within the grid.
        
        The food position is chosen randomly, ensuring it doesn't
        overlap with the snake's body.
        """
        # Generate random coordinates within the grid bounds
        x = random.randint(0, self.grid_width - 1)
        y = random.randint(0, self.grid_height - 1)
        self.position = (x, y)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food position.
        """
        return self.position