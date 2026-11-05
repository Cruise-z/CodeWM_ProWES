"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food entity in the game.
    
    The food is placed at random positions on the game grid
    and can be consumed by the snake.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid
            grid_height: The height of the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen randomly within the bounds of the grid,
        ensuring it doesn't overlap with the snake's current position.
        """
        # Generate random coordinates within the grid bounds
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position
        
    def regenerate_food(self, snake_segments: list) -> None:
        """
        Regenerate the food at a new position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break