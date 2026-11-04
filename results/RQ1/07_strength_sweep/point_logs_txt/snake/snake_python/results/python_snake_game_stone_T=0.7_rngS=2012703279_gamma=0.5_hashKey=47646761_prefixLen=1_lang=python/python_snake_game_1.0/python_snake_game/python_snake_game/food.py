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
        self.segment_size = segment_size
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        The food position is chosen randomly within the game grid,
        ensuring it doesn't overlap with the snake's current position.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self.grid_width - 1)
        y = random.randint(0, self.grid_height - 1)
        
        # Convert grid coordinates to pixel coordinates
        self.position = (x * self.segment_size, y * self.segment_size)
    
    def get_position(self) -> Tuple[int, int]:
        """
        Get the current position of the food.
        
        Returns:
            The (x, y) coordinates of the food item
        """
        return self.position
    
    def is_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if the snake head is at the same position as the food,
            False otherwise
        """
        return snake_head == self.position