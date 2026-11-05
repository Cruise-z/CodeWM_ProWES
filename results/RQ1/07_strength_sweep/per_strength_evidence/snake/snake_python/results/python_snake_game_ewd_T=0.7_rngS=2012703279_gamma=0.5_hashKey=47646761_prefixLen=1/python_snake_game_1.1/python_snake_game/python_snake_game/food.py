"""
Food entity implementation for the Python Snake Game.

This module contains the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food entity in the game.
    
    Food items are generated at random positions within the game area
    and are consumed by the snake when it collides with them.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the food with game grid dimensions.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.position: Tuple[int, int] = (0, 0)
        self._is_eaten = True  # Initially marked as eaten to trigger first generation
        
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate a new food item at a random position not occupied by the snake.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
        """
        # Keep generating until we find a position not occupied by the snake
        while True:
            # Generate random position within grid bounds
            x = random.randint(0, self.grid_width - 1)
            y = random.randint(0, self.grid_height - 1)
            
            # Convert grid position to pixel position
            pixel_x = x * self.segment_size
            pixel_y = y * self.segment_size
            
            # Check if this position is already occupied by the snake
            if (pixel_x, pixel_y) not in snake_segments:
                self.position = (pixel_x, pixel_y)
                self._is_eaten = False
                break
    
    def is_eaten(self) -> bool:
        """
        Check if the food has been eaten.
        
        Returns:
            True if the food has been eaten, False otherwise
        """
        return self._is_eaten
    
    def consume(self) -> None:
        """
        Mark the food as consumed.
        """
        self._is_eaten = True
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food
        """
        return self.position