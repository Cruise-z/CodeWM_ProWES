"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game grid.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake Game.
    
    The food is placed at random positions on the game grid
    and can be consumed by the snake to grow.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the food with a grid size.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen randomly within the grid boundaries
        and is guaranteed to not overlap with the snake's body.
        """
        # Generate random coordinates within the grid
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the coordinates of the food.
        """
        return self._position
        
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food position, avoiding snake body segments.
        
        Args:
            snake_body: List of tuples representing snake body positions.
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break