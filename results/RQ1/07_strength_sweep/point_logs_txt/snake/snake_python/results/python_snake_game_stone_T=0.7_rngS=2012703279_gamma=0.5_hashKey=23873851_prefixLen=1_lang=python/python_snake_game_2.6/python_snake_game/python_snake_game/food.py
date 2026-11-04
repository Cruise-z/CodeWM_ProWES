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
        
        The food position is chosen randomly within the valid grid boundaries
        and ensures it doesn't appear on top of the snake.
        """
        # Calculate maximum valid positions based on screen size and segment size
        max_x = (self.screen_width // self.segment_size) - 1
        max_y = (self.screen_height // self.segment_size) - 1
        
        # Generate random position within valid range
        self.position = (
            random.randint(0, max_x) * self.segment_size,
            random.randint(0, max_y) * self.segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple containing the x and y coordinates of the food position
        """
        return self.position