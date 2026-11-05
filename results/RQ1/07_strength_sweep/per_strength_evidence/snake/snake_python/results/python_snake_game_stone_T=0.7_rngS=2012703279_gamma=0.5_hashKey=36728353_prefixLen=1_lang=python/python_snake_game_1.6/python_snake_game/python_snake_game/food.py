"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food is a single point that the snake can eat to grow.
    It generates a new position each time it's consumed.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple of (x, y) coordinates for the food position
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen randomly within the grid boundaries.
        """
        width, height = self._grid_size
        self._position = (
            random.randint(0, width - 1),
            random.randint(0, height - 1)
        )
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method should be called when the snake eats the current food.
        """
        self._generate_food()
    
    def reset(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Reset the food to a new position with a new grid size.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
        """
        self._grid_size = grid_size
        self._generate_food()