"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the Food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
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
            Tuple representing the food position (x, y).
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The position is chosen randomly within the grid boundaries.
        """
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        within the game grid.
        """
        self._generate_food()