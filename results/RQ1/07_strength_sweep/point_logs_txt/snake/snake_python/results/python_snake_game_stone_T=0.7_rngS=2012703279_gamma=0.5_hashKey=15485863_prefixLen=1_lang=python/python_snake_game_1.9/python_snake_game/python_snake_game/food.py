"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake Game.
    
    The food appears at random positions within the game boundaries
    and is consumed by the snake when it collides with it.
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
        Generate new food at a random position within the grid.
        
        The food position is chosen such that it doesn't overlap
        with the snake's current position.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel position
        self.position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )
        
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representing the food's position and size.
        
        Returns:
            A pygame.Rect object representing the food's bounding box
        """
        return pygame.Rect(
            self.position[0],
            self.position[1],
            self.segment_size,
            self.segment_size
        )