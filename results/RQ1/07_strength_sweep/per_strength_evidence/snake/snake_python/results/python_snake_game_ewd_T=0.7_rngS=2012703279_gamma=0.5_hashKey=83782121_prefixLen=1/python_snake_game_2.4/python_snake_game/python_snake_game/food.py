"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food entity in the game.
    
    Food appears at random positions on the game grid and is consumed
    by the snake when it moves over the same position.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the food with a grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x,y coordinates of the food
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen such that it does not overlap with the snake.
        """
        # Generate random position within grid boundaries
        max_x = self._grid_size[0] - 1
        max_y = self._grid_size[1] - 1
        
        self._position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, ensuring it doesn't collide with snake.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a non-colliding position
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break