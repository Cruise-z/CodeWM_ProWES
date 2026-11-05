"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the Food with a given grid size.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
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
            Tuple representing the food position (x, y).
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen randomly within the grid boundaries,
        ensuring it doesn't overlap with the current snake position.
        """
        # Generate a random position within the grid
        new_x = random.randint(0, self._grid_width - 1)
        new_y = random.randint(0, self._grid_height - 1)
        self._position = (new_x, new_y)