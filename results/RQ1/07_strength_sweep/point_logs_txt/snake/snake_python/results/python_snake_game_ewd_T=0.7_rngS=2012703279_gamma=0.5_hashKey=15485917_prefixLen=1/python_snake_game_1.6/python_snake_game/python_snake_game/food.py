"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents food in the Snake game.
    
    The food is a collectible item that the snake can eat to grow longer.
    It generates new positions randomly within the game boundaries.
    """

    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten so it will generate on first call
        
    def generate_food(self, snake_positions: list) -> None:
        """
        Generate new food at a random position that doesn't overlap with the snake.
        
        Args:
            snake_positions: List of current snake segment positions
        """
        # Keep generating new positions until we find one not occupied by the snake
        while True:
            # Generate random position within grid bounds
            x = random.randint(0, self._grid_width - 1)
            y = random.randint(0, self._grid_height - 1)
            
            # Convert grid coordinates to pixel coordinates
            pixel_x = x * self._segment_size
            pixel_y = y * self._segment_size
            
            # Check if this position is already occupied by the snake
            if (pixel_x, pixel_y) not in snake_positions:
                self._position = (pixel_x, pixel_y)
                self._is_eaten = False
                break
                
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y) tuple in pixels
        """
        return self._position
        
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
        
    def set_eaten(self) -> None:
        """
        Mark the food as eaten.
        
        This should be called when the snake consumes the food.
        """
        self._is_eaten = True