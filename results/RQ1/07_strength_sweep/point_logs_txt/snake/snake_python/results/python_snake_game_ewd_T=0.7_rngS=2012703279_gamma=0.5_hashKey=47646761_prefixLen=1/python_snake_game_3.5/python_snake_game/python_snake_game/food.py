"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food entity in the game.
    
    The food appears at random positions on the game grid
    and can be eaten by the snake.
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
        Generate food at a random position within the grid.
        
        The food position is chosen randomly, ensuring it doesn't
        appear on the snake's current segments.
        """
        # Generate random coordinates within the grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position
        
    def regenerate_food(self, snake_segments: list) -> None:
        """
        Regenerate food at a new position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segments
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break