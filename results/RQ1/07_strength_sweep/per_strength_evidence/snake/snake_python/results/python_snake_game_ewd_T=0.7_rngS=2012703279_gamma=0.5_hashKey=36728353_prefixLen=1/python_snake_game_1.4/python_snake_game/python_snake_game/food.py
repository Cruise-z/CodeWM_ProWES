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
    Represents the food in the Snake Game.
    
    The food appears at random locations on the game grid and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each snake segment in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen such that it doesn't overlap with the snake.
        """
        # Generate random coordinates within the grid bounds
        grid_width, grid_height = self._grid_size
        segment_size = self._segment_size
        
        # Calculate maximum valid coordinates
        max_x = (grid_width // segment_size) - 1
        max_y = (grid_height // segment_size) - 1
        
        # Generate random position
        self._position = (
            random.randint(0, max_x) * segment_size,
            random.randint(0, max_y) * segment_size
        )
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, ensuring it doesn't overlap with snake.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            if self._position not in snake_segments:
                break
                
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the x, y coordinates of the food
        """
        return self._position