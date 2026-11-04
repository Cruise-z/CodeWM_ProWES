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
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten so it generates on first call
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with the snake.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a position not occupied by the snake
        while True:
            # Generate random position within grid bounds
            x = random.randint(0, self._grid_size[0] - 1)
            y = random.randint(0, self._grid_size[1] - 1)
            
            # Convert grid coordinates to pixel coordinates
            food_x = x * self._segment_size
            food_y = y * self._segment_size
            
            # Check if this position is already occupied by the snake
            if (food_x, food_y) not in snake_segments:
                self._position = (food_x, food_y)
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
        
    def mark_eaten(self) -> None:
        """
        Mark the food as eaten.
        """
        self._is_eaten = True