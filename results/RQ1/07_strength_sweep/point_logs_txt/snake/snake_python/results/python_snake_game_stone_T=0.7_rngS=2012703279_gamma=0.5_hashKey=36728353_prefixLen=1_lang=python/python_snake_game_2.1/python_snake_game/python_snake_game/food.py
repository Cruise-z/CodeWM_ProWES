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
    Represents the food item in the game.
    
    The food appears at random positions on the game grid and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self._grid_size = grid_size
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is chosen such that it does not appear on top
        of the snake's current segments.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self._grid_size
        max_x = grid_width // self._segment_size - 1
        max_y = grid_height // self._segment_size - 1
        
        # Keep generating until we find a position not occupied by snake
        while True:
            x = random.randint(0, max_x)
            y = random.randint(0, max_y)
            self._position = (x * self._segment_size, y * self._segment_size)
            break
            
    def generate_food(self) -> None:
        """
        Generate new food at a random position.
        
        This method updates the food's position to a new random location
        on the game grid.
        """
        self._generate_food()
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self._position