"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

import random
from typing import Tuple


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int, grid_height: int) -> None:
        """
        Initialize the Food with grid dimensions.
        
        Args:
            grid_width: The width of the game grid
            grid_height: The height of the game grid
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
            The (x, y) coordinates of the food
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new food position randomly on the grid.
        
        The food position is chosen randomly within the grid boundaries
        and will not overlap with the snake's body.
        """
        self._position = (
            random.randint(0, self._grid_width - 1),
            random.randint(0, self._grid_height - 1)
        )
    
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food position avoiding snake body.
        
        Args:
            snake_body: List of (x, y) tuples representing snake body segments
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break