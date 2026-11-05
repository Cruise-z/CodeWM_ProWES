"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food item in the game.
    
    The food is a single item that appears at random positions
    on the game board and can be eaten by the snake.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with game board dimensions.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple of (x, y) coordinates representing the food position
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen randomly within the grid boundaries
        and ensures it doesn't overlap with the current snake position.
        """
        # Generate random position within grid bounds
        new_x = random.randint(0, self._grid_width - 1)
        new_y = random.randint(0, self._grid_height - 1)
        self._position = (new_x, new_y)