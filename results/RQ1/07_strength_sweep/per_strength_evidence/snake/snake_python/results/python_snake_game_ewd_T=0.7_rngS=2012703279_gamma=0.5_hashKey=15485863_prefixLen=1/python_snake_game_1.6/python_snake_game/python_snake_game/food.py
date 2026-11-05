"""
Food entity module for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    The food is a single item that the snake can eat to grow longer.
    It appears at random positions on the game board.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate food at a random position on the game grid.
        
        The food position is chosen such that it does not overlap
        with the snake's current position.
        """
        # Generate random coordinates within the grid bounds
        grid_width, grid_height = self.grid_size
        max_x = grid_width // self.segment_size - 1
        max_y = grid_height // self.segment_size - 1
        
        # Generate random position
        self.position = (
            random.randint(0, max_x) * self.segment_size,
            random.randint(0, max_y) * self.segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self.position