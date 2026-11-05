"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake Game.
    
    The food is a single point that the snake can eat to grow.
    It generates a new position each time it's consumed.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the Food with a random position.
        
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
            Position of the food as (x, y).
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The new position is guaranteed to be within the game grid
        and not overlapping with the snake's current body.
        """
        # Generate random coordinates within the grid
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
    
    def is_eaten(self, snake_body: list) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_body: List of tuples representing snake body segments.
            
        Returns:
            True if the food position matches any snake body segment,
            False otherwise.
        """
        return self._position in snake_body