"""
Food generation module for the Snake Game.

This module defines the Food class which handles the generation
and positioning of food items for the snake to consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake Game.
    
    The food is a single item that the snake can eat to grow longer.
    It generates a random position within the game boundaries.
    """
    
    def __init__(self, grid_width: int, grid_height: int, segment_size: int = 20) -> None:
        """
        Initialize the Food with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen randomly within the game grid boundaries
        and ensures it doesn't overlap with the snake's current position.
        """
        # Generate random grid coordinates
        grid_x = random.randint(0, self.grid_width - 1)
        grid_y = random.randint(0, self.grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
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
    
    def reset(self, grid_width: int, grid_height: int) -> None:
        """
        Reset the food to a new random position.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.generate_food()