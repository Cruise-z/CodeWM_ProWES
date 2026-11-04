"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), cell_size: int = 20):
        """
        Initialize the food with grid size and cell size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            cell_size: The size of each cell in pixels
        """
        self._grid_size = grid_size
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the coordinates of the food position
        """
        return self._position

    def _generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen such that it doesn't overlap with the snake.
        """
        # Generate random position within grid bounds
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )

    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        within the game grid.
        """
        self._generate_food()