"""
Food generation implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake Game.
    
    The food is a single item that appears randomly on the game grid
    and is consumed by the snake to grow.
    """
    
    def __init__(self, grid_size: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: A tuple representing the (width, height) of the game grid
            segment_size: The size of each grid segment in pixels
        """
        self._grid_width, self._grid_height = grid_size
        self._segment_size = segment_size
        self._position = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate a new food position randomly on the grid.
        
        The food position is chosen such that it doesn't overlap with
        the snake's current position.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self._grid_width - 1)
        grid_y = random.randint(0, self._grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (grid_x * self._segment_size, 
                         grid_y * self._segment_size)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple representing the (x, y) coordinates of the food
        """
        return self._position
        
    def generate_food(self, snake_positions: list) -> None:
        """
        Generate new food at a random position, avoiding snake positions.
        
        Args:
            snake_positions: A list of tuples representing the snake's segment positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            
            # Check if the new food position overlaps with snake
            if self._position not in snake_positions:
                break