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
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            segment_size: The size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new position for the food item.
        
        The food position is randomly selected within the game grid,
        ensuring it aligns with the grid segments.
        """
        # Calculate maximum x and y positions based on grid size and segment size
        max_x = self.grid_width - self.segment_size
        max_y = self.grid_height - self.segment_size
        
        # Generate random positions that align with grid segments
        random_x = random.randint(0, max_x // self.segment_size) * self.segment_size
        random_y = random.randint(0, max_y // self.segment_size) * self.segment_size
        
        self.position = (random_x, random_y)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The (x, y) coordinates of the food item
        """
        return self.position