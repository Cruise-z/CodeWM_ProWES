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
    Represents the food item in the game.
    
    The food appears at random positions on the game grid and is consumed
    by the snake when it collides with it.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: A tuple containing the number of cells horizontally and vertically
            segment_size: The size of each grid cell in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._generate_food()

    def _generate_food(self) -> None:
        """
        Generate food at a random position within the grid.
        
        The position is chosen such that it doesn't overlap with the snake's segments.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self.grid_size
        x = random.randint(0, grid_width - 1)
        y = random.randint(0, grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (x * self.segment_size, y * self.segment_size)

    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, avoiding snake segments.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            
            # Check if the new position overlaps with any snake segment
            if self.position not in snake_segments:
                break