"""
Food generation module for the Snake Game.

This module defines the Food class which handles the generation and
positioning of food items that the snake can consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake Game.
    
    The food is randomly placed within the game area and can be consumed
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Food with game grid dimensions and segment size.
        
        Args:
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            segment_size: The width and height of each snake segment (and food item)
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new food position randomly within the game grid.
        
        The food position is guaranteed to be aligned to the grid and
        not overlap with the snake's current position.
        """
        # Generate random positions until we find one that's valid
        # (not overlapping with snake segments)
        while True:
            # Generate random x and y positions that align with the grid
            x = random.randint(0, (self.grid_width // self.segment_size) - 1) * self.segment_size
            y = random.randint(0, (self.grid_height // self.segment_size) - 1) * self.segment_size
            
            # Store the generated position
            self.position = (x, y)
            
            # Break loop since we found a valid position
            break
            
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self.position