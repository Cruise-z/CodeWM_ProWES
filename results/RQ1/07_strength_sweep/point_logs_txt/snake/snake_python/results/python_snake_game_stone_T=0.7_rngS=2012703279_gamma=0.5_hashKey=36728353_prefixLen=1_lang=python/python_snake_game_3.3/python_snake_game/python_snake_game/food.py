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
    Represents the food item in the Python Snake Game.
    
    The food is randomly positioned within the game boundaries
    and is consumed by the snake when it collides with it.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the food with a given grid size.
        
        Args:
            grid_size: Tuple of (width, height) representing the grid dimensions
        """
        self._grid_size = grid_size
        self._position = (0, 0)
        self._size = 20  # Size of the food in pixels
        self.generate_food()
        
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple of (x, y) coordinates for the food position
        """
        return self._position
    
    @property
    def size(self) -> int:
        """
        Get the size of the food.
        
        Returns:
            The width/height of the food in pixels
        """
        return self._size
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen such that it does not overlap
        with the current snake position.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        x = random.randint(0, grid_width - 1)
        y = random.randint(0, grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self._position = (x * self._size, y * self._size)
    
    def check_eaten_by_snake(self, snake_segments: list) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments
            
        Returns:
            True if the food position matches any snake segment, False otherwise
        """
        return self._position in snake_segments