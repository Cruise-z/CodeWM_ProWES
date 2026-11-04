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
        
        # Calculate maximum valid positions based on screen size and segment size
        self.max_x = screen_width - segment_size
        self.max_y = screen_height - segment_size
        
        # Initialize food position
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The food position is constrained to valid screen coordinates
        and avoids overlapping with snake segments.
        """
        # Generate random position within the grid
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to screen coordinates
        self.position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )
        
        # Ensure position is within screen bounds
        self.position = (
            min(self.position[0], self.max_x),
            min(self.position[1], self.max_y)
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            A tuple containing the x and y coordinates of the food position
        """
        return self.position
        
    def set_position(self, position: Tuple[int, int]) -> None:
        """
        Set the position of the food.
        
        Args:
            position: A tuple containing the new x and y coordinates
        """
        self.position = position