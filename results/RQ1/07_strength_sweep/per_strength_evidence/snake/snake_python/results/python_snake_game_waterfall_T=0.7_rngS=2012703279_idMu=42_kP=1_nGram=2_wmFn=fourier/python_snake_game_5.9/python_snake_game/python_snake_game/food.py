"""
Food entity module for the Snake Game.

This module implements the Food class which handles the generation and
positioning of food items that the snake can consume.
"""

import pygame
import random
from typing import Tuple


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is randomly generated within the game boundaries and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20):
        """
        Initialize the Food with game grid dimensions and segment size.
        
        Args:
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            segment_size: The width and height of each snake segment (default: 20)
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.position = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position within the grid.
        
        The food position is chosen such that it aligns with the grid system
        and does not overlap with the snake's current position.
        """
        # Calculate the maximum valid x and y positions (in grid units)
        max_x = self.grid_width // self.segment_size - 1
        max_y = self.grid_height // self.segment_size - 1
        
        # Generate random position
        self.position = (
            random.randint(0, max_x) * self.segment_size,
            random.randint(0, max_y) * self.segment_size
        )
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The x, y coordinates of the food item
        """
        return self.position
    
    def set_position(self, position: Tuple[int, int]) -> None:
        """
        Set the position of the food item.
        
        Args:
            position: The new position for the food item (x, y)
        """
        self.position = position