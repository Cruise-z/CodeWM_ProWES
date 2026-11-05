"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food item in the Snake game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple (x, y) representing the food's position.
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new random position for the food within the grid.
        
        The position is guaranteed to not overlap with the snake's body.
        """
        # Generate random coordinates within the grid boundaries
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        self._position = (x, y)
    
    def generate_food(self, snake_body: list) -> None:
        """
        Generate new food position, ensuring it doesn't overlap with snake body.
        
        Args:
            snake_body: List of (x, y) tuples representing snake segments.
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            if self._position not in snake_body:
                break