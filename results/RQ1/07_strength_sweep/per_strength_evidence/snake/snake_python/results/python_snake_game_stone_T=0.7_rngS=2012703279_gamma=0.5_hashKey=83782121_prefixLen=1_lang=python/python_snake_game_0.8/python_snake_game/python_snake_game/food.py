"""
Food entity implementation for the Python Snake Game.

This module defines the Food class which handles the generation
and positioning of food items in the game world.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake game.
    
    Food items are generated at random positions within the game area
    and are consumed by the snake when it collides with them.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self._generate_food()
    
    def _generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        The position is chosen such that it doesn't overlap with the snake's body.
        """
        # Generate random position within grid bounds
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel position
        self.position = (
            grid_x * self.segment_size,
            grid_y * self.segment_size
        )
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The x, y coordinates of the food item
        """
        return self.position
    
    def generate_food(self, snake_segments: list) -> None:
        """
        Generate new food at a random position, avoiding snake segments.
        
        Args:
            snake_segments: List of (x, y) tuples representing snake segments
        """
        # Keep generating until we find a non-overlapping position
        while True:
            self._generate_food()
            
            # Check if position overlaps with any snake segment
            if self.position not in snake_segments:
                break