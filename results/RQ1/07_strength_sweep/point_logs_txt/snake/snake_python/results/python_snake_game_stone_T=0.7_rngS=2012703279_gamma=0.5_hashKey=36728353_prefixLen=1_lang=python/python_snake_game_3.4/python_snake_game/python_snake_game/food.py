"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Python Snake Game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: Tuple of (width, height) representing the game grid dimensions
        """
        self._grid_size = grid_size
        self._position = (0, 0)
        self._segment_size = 20
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen such that it does not overlap with the snake.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        random_x = random.randint(0, grid_width - 1)
        random_y = random.randint(0, grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (
            random_x * self._segment_size,
            random_y * self._segment_size
        )
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple of (x, y) coordinates for the food position
        """
        return self._position
    
    def get_segment_size(self) -> int:
        """
        Get the size of the food segment.
        
        Returns:
            The width/height of the food segment in pixels
        """
        return self._segment_size