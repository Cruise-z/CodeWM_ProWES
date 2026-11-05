"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles food generation
and position management for the snake game.
"""

import random
from typing import Tuple


class Food:
    """
    Represents the food in the game.
    
    The food appears at random positions on the game grid
    and is consumed by the snake when it collides with it.
    """

    def __init__(self, grid_width: int = 800, grid_height: int = 600, cell_size: int = 10):
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in pixels
            grid_height: Height of the game grid in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y)
        """
        return self._position

    def _generate_food(self) -> None:
        """
        Generate a new position for the food within the grid.
        
        The position is chosen randomly such that it falls on a grid cell
        and is not occupied by the snake.
        """
        # Calculate maximum valid coordinates based on grid size and cell size
        max_x = (self._grid_width // self._cell_size) - 1
        max_y = (self._grid_height // self._cell_size) - 1
        
        # Generate random position
        self._position = (
            random.randint(0, max_x) * self._cell_size,
            random.randint(0, max_y) * self._cell_size
        )

    def generate_food(self, snake_segments: list = None) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of snake segment positions to avoid
        """
        if snake_segments is None:
            snake_segments = []
            
        # Keep generating until we find a position not occupied by snake
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break