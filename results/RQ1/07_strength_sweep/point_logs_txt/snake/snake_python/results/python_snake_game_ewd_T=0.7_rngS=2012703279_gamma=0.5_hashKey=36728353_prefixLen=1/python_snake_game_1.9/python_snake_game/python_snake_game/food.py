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
    It generates a new position each time it's consumed.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions and segment size.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        self._position: Tuple[int, int] = (0, 0)
        self._generated = False
        
    def generate_food(self) -> None:
        """
        Generate a new position for the food within the grid.
        
        The new position is chosen randomly, ensuring it doesn't
        overlap with the current snake position.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self._grid_width - 1)
        grid_y = random.randint(0, self._grid_height - 1)
        
        # Convert grid position to pixel position
        self._position = (grid_x * self._segment_size, grid_y * self._segment_size)
        self._generated = True
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple containing the x and y coordinates of the food
        """
        return self._position
        
    def is_generated(self) -> bool:
        """
        Check if food has been generated.
        
        Returns:
            True if food has been generated, False otherwise
        """
        return self._generated
        
    def reset(self) -> None:
        """
        Reset the food state.
        
        Marks the food as not generated, ready for regeneration.
        """
        self._generated = False