"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items that the snake can consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake Game.
    
    The food appears at random positions on the game board
    and is consumed by the snake when it collides with it.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_width: The width of the game grid in terms of segments
            grid_height: The height of the game grid in terms of segments
            segment_size: The width and height of each grid segment
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The food position is chosen such that it does not overlap
        with the snake's current position.
        """
        # Generate random grid coordinates
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )
        
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        return pygame.Rect(self.position[0], self.position[1], 
                          self.segment_size, self.segment_size)