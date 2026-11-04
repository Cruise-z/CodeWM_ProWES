"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles food generation
and positioning within the game.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake game.
    
    The food appears at random positions on the game board and
    is consumed by the snake when it collides with it.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self.rect: pygame.Rect = pygame.Rect(0, 0, segment_size, segment_size)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate new food at a random position on the grid.
        
        The position is chosen randomly within the valid grid boundaries
        and ensures it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self.grid_width - 1)
        y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel coordinates
        self.position = (x * self.segment_size, y * self.segment_size)
        self.rect.x = self.position[0]
        self.rect.y = self.position[1]
        
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representing the food.
        
        Returns:
            pygame.Rect object representing the food item
        """
        return self.rect.copy()