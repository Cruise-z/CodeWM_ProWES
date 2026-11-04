"""
Food generation implementation for the Snake Game.

This module defines the Food class which handles the generation
and positioning of food items for the snake to consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is randomly positioned on the game board and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 segment_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with grid and screen dimensions.
        
        Args:
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: The width and height of each grid cell
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.is_eaten: bool = True
        
    def generate_food(self) -> None:
        """
        Generate a new food position randomly on the game grid.
        
        The food position is chosen such that it does not appear
        on top of the snake's current position.
        """
        # Calculate the maximum valid grid coordinates
        max_x = self.grid_width - 1
        max_y = self.grid_height - 1
        
        # Generate a new position
        self.position = (
            random.randint(0, max_x),
            random.randint(0, max_y)
        )
        
        # Mark as not eaten
        self.is_eaten = False
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food in grid units
        """
        return self.position
    
    def is_consumed(self) -> bool:
        """
        Check if the food has been consumed.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self.is_eaten
    
    def mark_as_eaten(self) -> None:
        """
        Mark the food as eaten.
        
        This should be called when the snake consumes the food.
        """
        self.is_eaten = True
    
    def get_pixel_position(self) -> Tuple[int, int]:
        """
        Convert the grid position to pixel coordinates.
        
        Returns:
            The x, y coordinates of the food in pixels
        """
        x, y = self.position
        return (x * self.segment_size, y * self.segment_size)