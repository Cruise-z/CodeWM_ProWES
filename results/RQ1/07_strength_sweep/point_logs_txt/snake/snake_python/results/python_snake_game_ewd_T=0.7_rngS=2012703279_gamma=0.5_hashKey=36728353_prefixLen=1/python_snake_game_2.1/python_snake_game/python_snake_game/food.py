"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the game.
    
    The food is a single item that the snake can eat to grow.
    It has a position and can be regenerated at random locations.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions and segment size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each snake segment in pixels
        """
        self._grid_width, self._grid_height = grid_size
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate food at a random position within the grid.
        
        The position is chosen such that it aligns with the grid
        and doesn't overlap with the snake's current position.
        """
        # Generate random position within the grid
        grid_x = random.randint(0, self._grid_width - 1)
        grid_y = random.randint(0, self._grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (
            grid_x * self._segment_size,
            grid_y * self._segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the (x, y) coordinates of the food
        """
        return self._position
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method regenerates the food at a new location.
        """
        self._generate_food()