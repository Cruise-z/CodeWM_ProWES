"""
Food generation implementation for the Snake Game.

This module defines the Food class which handles the generation and 
positioning of food items in the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents food in the Snake Game.
    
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
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food position
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new food position at a random location on the grid.
        
        The food position is chosen randomly within the bounds of the grid,
        ensuring it doesn't overlap with the snake's current segments.
        """
        # Generate random coordinates within the grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating new positions until we find one not occupied by snake
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break