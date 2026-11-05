"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles the generation
and positioning of food items in the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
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
        self._position = (0, 0)
        self._generate_food()
    
    @property
    def position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the food position (x, y)
        """
        return self._position
    
    def _generate_food(self) -> None:
        """
        Generate a new food position randomly within the grid.
        
        The food position is chosen such that it doesn't overlap
        with the snake's current segments.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self._grid_width - 1)
        grid_y = random.randint(0, self._grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (
            grid_x * self._segment_size,
            grid_y * self._segment_size
        )
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, ensuring it doesn't collide with snake.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a non-colliding position
        while True:
            self._generate_food()
            
            # Check if the new position collides with any snake segment
            if self._position not in snake_segments:
                break
    
    def get_rect(self) -> pygame.Rect:
        """
        Get a pygame.Rect object representing the food.
        
        Returns:
            A pygame.Rect object representing the food item
        """
        x, y = self._position
        return pygame.Rect(x, y, self._segment_size, self._segment_size)