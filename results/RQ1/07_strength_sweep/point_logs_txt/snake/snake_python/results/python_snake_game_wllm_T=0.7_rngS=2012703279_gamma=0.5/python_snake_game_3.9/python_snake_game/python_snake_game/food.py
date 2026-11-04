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
    
    Food appears at random positions on the game grid and can be eaten
    by the snake to grow and increase score.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid size and segment size.
        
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
        # Keep generating until we find a non-overlapping position
        while self._is_eaten:
            # Generate random position within grid bounds
            grid_x = random.randint(0, self.grid_size[0] - 1)
            grid_y = random.randint(0, self.grid_size[1] - 1)
            
            # Convert grid position to screen position
            self.position = (
                grid_x * self.segment_size,
                grid_y * self.segment_size
            )
            
            # Check if this position overlaps with any snake segment
            if self.position not in snake_segments:
                self._is_eaten = False
                break
                
    def consume(self) -> None:
        """
        Mark the food as consumed.
        
        This indicates that the food should be regenerated on the next update.
        """
        self._is_eaten = True
        
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
        
    def reset(self) -> None:
        """
        Reset the food state to be ready for regeneration.
        """
        self._is_eaten = True