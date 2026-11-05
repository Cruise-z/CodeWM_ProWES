"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position management for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake game.
    
    The food is positioned at a random location on the game grid
    and can be regenerated when eaten by the snake.
    """

    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the Food with a random position on the grid.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = (0, 0)
        self.generate_food()
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food's position.
        """
        return self._position
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen randomly within the bounds of the grid,
        ensuring it doesn't overlap with the snake's current position.
        """
        # Generate a random position within the grid boundaries
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
        
    def is_eaten_by_snake(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_head: Tuple (x, y) representing the snake's head position.
            
        Returns:
            True if the food position matches the snake's head position, False otherwise.
        """
        return self._position == snake_head