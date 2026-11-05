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
    
    The food is randomly positioned within the game area
    and is consumed by the snake when it collides with it.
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
        self._is_eaten = True  # Start as eaten so it generates on first call
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't collide with the snake.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a position not occupied by the snake
        while True:
            # Generate random position within grid bounds
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            
            # Convert grid position to pixel position
            pixel_x = x * self._segment_size
            pixel_y = y * self._segment_size
            
            # Check if this position collides with any snake segment
            if (pixel_x, pixel_y) not in snake_segments:
                self._position = (pixel_x, pixel_y)
                self._is_eaten = False
                break
                
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position
        
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
        
    def set_eaten(self, eaten: bool) -> None:
        """
        Mark the food as eaten or not eaten.
        
        Args:
            eaten: Boolean indicating whether the food is eaten
        """
        self._is_eaten = eaten