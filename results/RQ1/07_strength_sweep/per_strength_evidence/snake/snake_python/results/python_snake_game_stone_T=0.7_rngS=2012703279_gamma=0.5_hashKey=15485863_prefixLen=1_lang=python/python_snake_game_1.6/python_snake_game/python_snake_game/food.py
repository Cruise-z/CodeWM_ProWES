"""
Food generation module for the Python Snake Game.

This module defines the Food class which handles the generation and
positioning of food items that the snake can eat to grow.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food item in the Snake game.
    
    The food is randomly positioned within the game area and can be eaten
    by the snake to increase its length.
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
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position.
        
        The food position is chosen randomly within the game grid, ensuring
        it doesn't overlap with the snake's current position.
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
    
    def is_eaten(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the food has been eaten by the snake.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if the snake head is at the same position as the food, False otherwise
        """
        return snake_head == self.position