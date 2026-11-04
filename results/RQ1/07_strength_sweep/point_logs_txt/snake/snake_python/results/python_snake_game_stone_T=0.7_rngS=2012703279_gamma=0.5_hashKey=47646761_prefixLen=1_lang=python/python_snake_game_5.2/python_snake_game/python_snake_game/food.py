"""
Food entity implementation for the snake game.

This module contains the Food class which handles food generation
and position tracking.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the snake game.
    
    The food is represented as a single coordinate on the game grid.
    """
    
    def __init__(self, grid_size: Tuple[int, int], initial_position: Tuple[int, int] = None):
        """
        Initialize the food with a grid size and optional initial position.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
            initial_position: Optional tuple of (x, y) coordinates for initial food position
        """
        self._grid_width, self._grid_height = grid_size
        self._position = initial_position if initial_position else self._generate_random_position()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple of (x, y) coordinates representing the food position
        """
        return self._position
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with the snake.
        
        Args:
            snake_segments: List of (x, y) coordinates representing snake segments
        """
        # Keep generating positions until we find one not occupied by the snake
        while True:
            new_position = self._generate_random_position()
            if new_position not in snake_segments:
                self._position = new_position
                break
    
    def _generate_random_position(self) -> Tuple[int, int]:
        """
        Generate a random position within the grid boundaries.
        
        Returns:
            Tuple of (x, y) coordinates within the grid
        """
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        return (x, y)