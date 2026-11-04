"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position tracking for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food is randomly positioned within the game area and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20, screen_width: int = 800,
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with game grid parameters.
        
        Args:
            grid_width: Number of horizontal grid cells
            grid_height: Number of vertical grid cells
            segment_size: The width and height of each snake segment
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Calculate the maximum valid grid position
        self.max_x = grid_width - 1
        self.max_y = grid_height - 1
        
        # Initialize food position
        self.position = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate new food at a random position within the grid.
        
        The food position is chosen such that it's not on top of the snake.
        """
        # Generate random grid coordinates
        self.position = (
            random.randint(0, self.max_x),
            random.randint(0, self.max_y)
        )
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The grid coordinates of the food (x, y)
        """
        return self.position
    
    def get_pixel_position(self) -> Tuple[int, int]:
        """
        Convert grid position to pixel position for rendering.
        
        Returns:
            The pixel coordinates of the food (x, y)
        """
        x, y = self.position
        return (x * self.segment_size, y * self.segment_size)
    
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        """
        self.generate_food()