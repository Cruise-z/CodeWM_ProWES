"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game grid.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food entity in the game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow and increase score.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: The (width, height) of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()

    def _generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen randomly within the grid boundaries
        and is guaranteed to not overlap with the snake's current position.
        """
        # Generate random position within grid
        grid_width, grid_height = self._grid_size
        x = random.randint(0, grid_width - 1)
        y = random.randint(0, grid_height - 1)
        
        # Convert to pixel coordinates
        self._position = (x * self._segment_size, y * self._segment_size)

    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food in pixels
        """
        return self._position

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            
            # Check if food position overlaps with snake
            if self._position not in snake_segments:
                break