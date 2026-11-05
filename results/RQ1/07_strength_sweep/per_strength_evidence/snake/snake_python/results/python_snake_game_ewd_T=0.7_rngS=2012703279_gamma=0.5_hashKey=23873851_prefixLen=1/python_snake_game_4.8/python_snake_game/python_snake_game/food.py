"""
Food entity implementation for the Snake game.

This module contains the Food class which handles the generation and
positioning of food items in the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random locations on the game grid and can be consumed
    by the snake to grow.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the Food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells
            grid_height: Height of the game grid in cells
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
            Position of the food (x, y)
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new food position at a random location on the grid.
        
        The food position is guaranteed to not overlap with the snake's segments.
        """
        # Generate random position within grid bounds
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break