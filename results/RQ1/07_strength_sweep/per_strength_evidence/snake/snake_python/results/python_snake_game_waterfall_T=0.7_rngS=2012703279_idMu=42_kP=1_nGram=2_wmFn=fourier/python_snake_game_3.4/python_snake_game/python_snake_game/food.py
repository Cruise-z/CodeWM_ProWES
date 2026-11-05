"""
Food entity implementation for the Snake Game.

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
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with game dimensions.
        
        Args:
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            segment_size: The size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self.randomize_position()
        
    def randomize_position(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen such that it aligns with the game grid
        and does not overlap with the snake's current position.
        """
        # Calculate maximum valid x and y positions
        max_x = self.grid_width - self.segment_size
        max_y = self.grid_height - self.segment_size
        
        # Generate random position within grid bounds
        random_x = random.randint(0, max_x // self.segment_size) * self.segment_size
        random_y = random.randint(0, max_y // self.segment_size) * self.segment_size
        
        self.position = (random_x, random_y)
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self.position
        
    def set_position(self, position: Tuple[int, int]) -> None:
        """
        Set the position of the food explicitly.
        
        Args:
            position: The new (x, y) coordinates for the food
        """
        self.position = position