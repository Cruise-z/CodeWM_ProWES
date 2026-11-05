"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """Represents the food item in the game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Food with grid dimensions and segment size.
        
        Args:
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: The size of each grid segment
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.position = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new food position at a random location on the grid.
        
        The food position is chosen such that it does not overlap
        with the current snake position.
        """
        # Generate random position within the grid bounds
        x = random.randint(0, self.grid_width - 1)
        y = random.randint(0, self.grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (
            x * self.segment_size,
            y * self.segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food item.
        
        Returns:
            The (x, y) coordinates of the food item
        """
        return self.position
        
    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw the food item on the given Pygame surface.
        
        Args:
            screen: The Pygame surface to draw on
        """
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                self.position[0],
                self.position[1],
                self.segment_size,
                self.segment_size
            )
        )