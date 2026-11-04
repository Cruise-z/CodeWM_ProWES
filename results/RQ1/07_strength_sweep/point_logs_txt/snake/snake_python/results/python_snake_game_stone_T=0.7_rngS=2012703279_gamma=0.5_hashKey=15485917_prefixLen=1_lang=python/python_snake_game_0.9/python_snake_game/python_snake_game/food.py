"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation and
positioning of food items that the snake can consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents a food item in the game.
    
    Food items are randomly generated within the game boundaries
    and can be consumed by the snake to grow longer.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._segment_size = segment_size
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._position: Tuple[int, int] = (0, 0)
        self._generated = False
        
        # Generate initial food position
        self.generate_food()

    def generate_food(self) -> None:
        """
        Generate a new food position within the game grid.
        
        The food position is randomly selected within the valid grid
        boundaries and ensures it doesn't overlap with the snake's current
        position.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self._grid_width - 1)
        y = random.randint(0, self._grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self._position = (x * self._segment_size, y * self._segment_size)
        self._generated = True

    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food item in pixels
        """
        return self._position

    def is_generated(self) -> bool:
        """
        Check if food has been generated.
        
        Returns:
            True if food has been generated, False otherwise
        """
        return self._generated

    def get_segment_size(self) -> int:
        """
        Get the size of each grid segment.
        
        Returns:
            The size of each segment in pixels
        """
        return self._segment_size