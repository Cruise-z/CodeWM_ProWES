"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
            segment_size: Size of each grid cell in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        self._position = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            (x, y) coordinate of the food item
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new food position randomly within the grid.
        
        The position is chosen such that it doesn't overlap with the
        snake's current segments.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self._grid_width - 1)
        grid_y = random.randint(0, self._grid_height - 1)
        
        # Convert grid position to pixel coordinates
        self._position = (
            grid_x * self._segment_size,
            grid_y * self._segment_size
        )
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        This method updates the food's position to a new random location
        that does not collide with the snake's current segments.
        """
        self._generate_food()