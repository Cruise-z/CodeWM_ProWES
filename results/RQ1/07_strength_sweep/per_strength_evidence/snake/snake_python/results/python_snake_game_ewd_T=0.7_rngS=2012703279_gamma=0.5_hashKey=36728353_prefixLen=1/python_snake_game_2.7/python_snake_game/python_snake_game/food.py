"""
Food generation implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game grid.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the game.
    
    The food appears at random positions on the game grid and is consumed
    by the snake when it collides with it.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
        self._position = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen such that it doesn't overlap with the snake.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        max_x = grid_width // self._segment_size - 1
        max_y = grid_height // self._segment_size - 1
        
        # Generate random coordinates
        x = random.randint(0, max_x)
        y = random.randint(0, max_y)
        
        # Convert to pixel coordinates
        self._position = (x * self._segment_size, y * self._segment_size)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple representing the (x, y) coordinates of the food
        """
        return self._position
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, ensuring it doesn't overlap with snake.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            
            # Check if food position overlaps with any snake segment
            if self._position not in snake_segments:
                break