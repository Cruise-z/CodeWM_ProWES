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
    
    The food appears at random positions on the game board and can be eaten
    by the snake to grow longer.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
        Args:
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: The size of each grid cell in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen randomly within the grid boundaries
        and ensures it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel position
        self.position = (grid_x * self.segment_size, grid_y * self.segment_size)
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, avoiding snake segments.
        
        Args:
            snake_segments: List of tuples representing snake segments positions
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            
            # Check if food position overlaps with any snake segment
            if self.position not in snake_segments:
                break
                
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            Tuple[int, int]: The x, y coordinates of the food position
        """
        return self.position