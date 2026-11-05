"""
Food entity module for the Python Snake Game.

This module contains the Food class which handles food generation
and position management for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food item in the game.
    
    The food is a single position on the game grid that the snake can eat
    to grow and increase its score.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a random position.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height).
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = self._generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food position.
        """
        return self._position

    def _generate_food(self) -> Tuple[int, int]:
        """
        Generate a random position for the food within the grid.
        
        Returns:
            A random (x, y) position within the grid boundaries.
        """
        width, height = self._grid_size
        x = random.randint(0, width - 1)
        y = random.randint(0, height - 1)
        return (x, y)

    def generate_food(self) -> Tuple[int, int]:
        """
        Generate new food at a random position.
        
        Returns:
            The new (x, y) position of the generated food.
        """
        self._position = self._generate_food()
        return self._position