"""
Food generation module for the Snake game.

This module defines the Food class which handles the generation
and positioning of food items for the snake to consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake game.
    
    The food is randomly positioned within the game area and
    can be consumed by the snake to grow longer.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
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
        Generate a new food position within the grid.
        
        The food position is randomly selected within the valid grid bounds
        and ensures it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid boundaries
        grid_x = random.randint(0, self._grid_width - 1)
        grid_y = random.randint(0, self._grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (
            grid_x * self._segment_size,
            grid_y * self._segment_size
        )
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a position not occupied by snake
        while True:
            self._generate_food()
            
            # Check if position overlaps with any snake segment
            if self._position not in snake_segments:
                break
                
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food item
        """
        return self._position