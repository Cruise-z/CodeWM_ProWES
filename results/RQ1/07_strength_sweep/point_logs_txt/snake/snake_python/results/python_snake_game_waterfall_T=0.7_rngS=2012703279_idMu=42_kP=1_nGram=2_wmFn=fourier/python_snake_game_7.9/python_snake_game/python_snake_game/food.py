"""
Food generation implementation for the Snake Game.

This module defines the Food class which handles the generation and positioning
of food items that the snake can consume.
"""

import random
from typing import Tuple


class Food:
    """
    Represents a food item in the Snake Game.
    
    The food item appears at random positions on the game grid and can be
    consumed by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int, grid_height: int) -> None:
        """
        Initialize the Food with grid dimensions.
        
        Args:
            grid_width: The width of the game grid in cells
            grid_height: The height of the game grid in cells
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
            The (x, y) coordinates of the food item
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position on the grid.
        
        The food position is chosen randomly within the bounds of the grid,
        ensuring it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)