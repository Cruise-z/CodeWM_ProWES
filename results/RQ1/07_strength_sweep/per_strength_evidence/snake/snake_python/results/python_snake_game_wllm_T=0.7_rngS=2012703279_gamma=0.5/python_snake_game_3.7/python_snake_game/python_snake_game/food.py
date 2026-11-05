"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food entity in the game.
    
    Food appears at random positions on the game grid and is consumed
    by the snake to grow longer.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid dimensions and segment size.
        
        Args:
            grid_size: The number of cells in the grid (width, height)
            segment_size: The width and height of each grid cell
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten to trigger generation
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate food at a random position that doesn't overlap with the snake.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating new positions until we find one not occupied by the snake
        while self._is_eaten:
            # Generate random position within grid bounds
            grid_width, grid_height = self.grid_size
            x = random.randint(0, grid_width - 1)
            y = random.randint(0, grid_height - 1)
            
            # Convert grid coordinates to screen coordinates
            self.position = (x * self.segment_size, y * self.segment_size)
            
            # Check if this position overlaps with any snake segment
            if self.position not in snake_segments:
                self._is_eaten = False
                break
                
    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This indicates that the food should be regenerated.
        """
        self._is_eaten = True
        
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten