"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20, screen_width: int = 800,
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with game grid parameters.
        
        Args:
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: Size of each grid cell in pixels
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new position for the food item.
        
        The food position is randomly selected within the game grid
        and aligned to the grid cells.
        """
        # Calculate maximum grid positions
        max_x = self.grid_width - 1
        max_y = self.grid_height - 1
        
        # Generate random grid coordinates
        grid_x = random.randint(0, max_x)
        grid_y = random.randint(0, max_y)
        
        # Convert grid coordinates to pixel coordinates
        pixel_x = grid_x * self.segment_size
        pixel_y = grid_y * self.segment_size
        
        # Ensure food doesn't spawn outside screen boundaries
        # (though this shouldn't happen with proper grid calculations)
        self.position = (
            min(pixel_x, self.screen_width - self.segment_size),
            min(pixel_y, self.screen_height - self.segment_size)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The (x, y) coordinates of the food item in pixels
        """
        return self.position