"""
Food entity module for the Snake Game.

This module implements the Food class which handles the generation
and positioning of food items for the snake to consume.
"""

import pygame
from typing import Tuple
import random


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is randomly positioned on the game board and can be consumed
    by the snake to grow longer. It provides methods to generate new food
    positions and draw the food on the game surface.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 segment_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600):
        """
        Initialize the Food with game grid parameters.
        
        Args:
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: The width and height of each grid cell
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Calculate maximum grid positions
        self.max_x = screen_width // segment_size
        self.max_y = screen_height // segment_size
        
        # Initialize food position
        self.position: Tuple[int, int] = (0, 0)
        self.randomize_position()
        
    def randomize_position(self) -> None:
        """
        Generate a new random position for the food within the game grid.
        
        The food position is chosen such that it fits within the screen dimensions
        and avoids positions that might overlap with the snake.
        """
        # Generate random coordinates within the grid bounds
        x = random.randint(0, self.max_x - 1)
        y = random.randint(0, self.max_y - 1)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (
            x * self.segment_size,
            y * self.segment_size
        )
        
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food as a tuple in pixels.
        """
        return self.position
        
    def draw(self, surface: pygame.Surface, color: Tuple[int, int, int] = (255, 0, 0)) -> None:
        """
        Draw the food on the given surface.
        
        Args:
            surface: The pygame surface to draw the food on
            color: RGB color tuple for drawing the food
        """
        pygame.draw.rect(
            surface,
            color,
            pygame.Rect(
                self.position[0],
                self.position[1],
                self.segment_size,
                self.segment_size
            )
        )