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
    
    The food is a single item that the snake can eat to grow longer.
    It generates new positions randomly within the game boundaries.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions and segment size.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen such that it's within the game grid
        and doesn't overlap with the snake's current position.
        """
        # Generate random position within grid bounds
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
            The (x, y) coordinates of the food in pixels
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
            if self._position not in snake_segments:
                break