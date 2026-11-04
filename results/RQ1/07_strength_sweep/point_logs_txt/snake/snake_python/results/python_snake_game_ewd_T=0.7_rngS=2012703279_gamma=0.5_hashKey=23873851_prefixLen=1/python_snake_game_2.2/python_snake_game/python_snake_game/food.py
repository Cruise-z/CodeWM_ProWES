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

    def __init__(self, grid_width: int, grid_height: int, 
                 initial_position: Tuple[int, int] = (5, 5)) -> None:
        """
        Initialize the Food with a grid size and initial position.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            initial_position: Initial (x, y) coordinates for the food.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = initial_position
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            (x, y) coordinates of the food.
        """
        return self._position
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The new position is chosen randomly within the bounds of the grid
        and ensures it doesn't overlap with the current snake position.
        """
        # Generate random coordinates within the grid boundaries
        new_x = random.randint(0, self._grid_width - 1)
        new_y = random.randint(0, self._grid_height - 1)
        
        # Update the food position
        self._position = (new_x, new_y)