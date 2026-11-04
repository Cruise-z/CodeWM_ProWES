"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and position management for the snake game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake game.
    
    The food appears at random positions on the game board and
    can be consumed by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Food with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate food at a random position on the game grid.
        
        The food position is chosen randomly within the valid grid boundaries.
        The position is snapped to the grid coordinates.
        """
        # Generate random grid coordinates
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The pixel coordinates of the food (x, y)
        """
        return self.position