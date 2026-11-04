"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food is randomly placed on the game grid and can be eaten by the snake.
    It provides methods to generate new food positions and retrieve the current food position.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the food with a random position on the grid.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = self._generate_food()
        
    def _generate_food(self) -> Tuple[int, int]:
        """
        Generate a new random position for the food.
        
        Returns:
            A tuple representing the x and y coordinates of the new food position.
        """
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        return (x, y)
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        on the game grid.
        """
        self._position = self._generate_food()
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the x and y coordinates of the food.
        """
        return self._position