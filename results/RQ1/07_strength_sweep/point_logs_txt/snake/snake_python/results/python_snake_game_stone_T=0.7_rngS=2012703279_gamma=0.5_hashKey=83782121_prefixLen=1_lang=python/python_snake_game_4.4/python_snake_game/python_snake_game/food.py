"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents a food item in the game.
    
    Food items are randomly generated within the game boundaries
    and consumed by the snake to grow.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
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
            The (x, y) position of the food item
        """
        return self._position

    def _generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        The position is chosen such that it does not overlap with
        the snake's current segments.
        """
        # Generate random position within grid boundaries
        new_x = random.randint(0, self._grid_width - 1)
        new_y = random.randint(0, self._grid_height - 1)
        self._position = (new_x, new_y)

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't collide with snake.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake body segments
        """
        # Keep generating until we find a non-colliding position
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break