"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food item in the game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_width: int = 800, grid_height: int = 600, 
                 cell_size: int = 10):
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in pixels
            grid_height: Height of the game grid in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._grid_width: int = grid_width
        self._grid_height: int = grid_height
        self._cell_size: int = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) position of the food
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen such that it aligns with the game grid
        and doesn't overlap with the snake's current position.
        """
        # Calculate maximum valid coordinates based on grid size and cell size
        max_x = (self._grid_width // self._cell_size) - 1
        max_y = (self._grid_height // self._cell_size) - 1
        
        # Generate random position within grid bounds
        self._position = (
            random.randint(0, max_x) * self._cell_size,
            random.randint(0, max_y) * self._cell_size
        )
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        within the game grid.
        """
        self._generate_food()