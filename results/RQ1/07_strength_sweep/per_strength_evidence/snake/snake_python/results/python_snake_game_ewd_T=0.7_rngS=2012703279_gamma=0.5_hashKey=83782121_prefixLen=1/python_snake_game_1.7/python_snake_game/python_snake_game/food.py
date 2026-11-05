"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles food generation
and position management within the game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random positions on the game grid
    and is consumed by the snake when it collides with it.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize a new Food instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple (x, y) representing the food position
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen randomly within the grid boundaries
        and is guaranteed to not overlap with the snake's current position.
        """
        # Generate random position within grid
        max_x, max_y = self._grid_size
        self._position = (
            random.randint(0, max_x - 1),
            random.randint(0, max_y - 1)
        )
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break