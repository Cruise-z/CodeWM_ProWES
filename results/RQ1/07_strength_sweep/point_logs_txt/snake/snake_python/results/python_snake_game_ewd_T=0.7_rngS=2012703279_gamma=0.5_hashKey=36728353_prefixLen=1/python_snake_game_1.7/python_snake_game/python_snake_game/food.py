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
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen randomly within the grid boundaries
        and is guaranteed to be within the playable area.
        """
        # Calculate maximum valid coordinates
        max_x = self._grid_width - 1
        max_y = self._grid_height - 1
        
        # Generate random position within grid
        rand_x = random.randint(0, max_x)
        rand_y = random.randint(0, max_y)
        
        # Convert grid coordinates to pixel coordinates
        self._position = (
            rand_x * self._segment_size,
            rand_y * self._segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Position of the food as (x, y) tuple in pixels
        """
        return self._position
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method should be called when the snake eats the current food.
        """
        self._generate_food()
        
    def reset(self, grid_width: int, grid_height: int) -> None:
        """
        Reset the food with new grid dimensions.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._generate_food()