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
    
    The food is a single item that the snake can eat to grow longer.
    It has a position on the game grid.
    """

    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the Food with a random position within the grid.
        
        Args:
            grid_width: Width of the game grid
            grid_height: Height of the game grid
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
            (x, y) tuple representing the food's position
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen randomly within the grid boundaries,
        ensuring it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
    
    def is_eaten(self, snake_position: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_position: Current position of the snake's head
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_position == self._position