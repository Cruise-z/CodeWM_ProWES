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
    
    Food appears at random locations on the game grid and can be eaten
    by the snake to grow longer.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 segment_size: int = 20) -> None:
        """
        Initialize the food with grid size and segment size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The width and height of each grid cell
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._generate_food()
        
    def _generate_food(self) -> None:
        """
        Generate food at a random position on the grid.
        
        The position is chosen such that it doesn't collide with the snake's
        current segments.
        """
        # Generate random position within grid bounds
        grid_width, grid_height = self.grid_size
        rand_x = random.randint(0, grid_width - 1)
        rand_y = random.randint(0, grid_height - 1)
        
        # Convert grid coordinates to screen coordinates
        self.position = (rand_x * self.segment_size, rand_y * self.segment_size)
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food position, avoiding collision with snake segments.
        
        Args:
            snake_segments: List of current snake segment positions
        """
        # Keep generating until we find a non-colliding position
        while True:
            self._generate_food()
            if self.position not in snake_segments:
                break
                
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's area
        """
        return pygame.Rect(self.position[0], self.position[1], 
                          self.segment_size, self.segment_size)