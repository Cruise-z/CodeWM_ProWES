"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and position management for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food appears at random positions on the game screen and
    is consumed by the snake when it collides with it.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20,
                 segment_size: int = 20, screen_width: int = 800,
                 screen_height: int = 600) -> None:
        """
        Initialize the Food with grid dimensions and screen parameters.
        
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
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The food position is calculated based on the grid dimensions
        and segment size to ensure it aligns with the game grid.
        """
        # Calculate maximum grid positions
        max_x = self.grid_width - 1
        max_y = self.grid_height - 1
        
        # Generate random grid coordinates
        grid_x = random.randint(0, max_x)
        grid_y = random.randint(0, max_y)
        
        # Convert grid coordinates to screen coordinates
        screen_x = grid_x * self.segment_size
        screen_y = grid_y * self.segment_size
        
        # Set the food position
        self.position = (screen_x, screen_y)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple containing the x and y coordinates of the food position
        """
        return self.position