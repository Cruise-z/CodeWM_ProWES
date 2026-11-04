"""
Food generation module for the Snake Game.

This module defines the Food class which handles the generation and
positioning of food items that the snake can consume.
"""

from typing import Tuple
import random
import pygame


class Food:
    """
    Represents the food in the Snake Game.
    
    The food is a collectible item that appears randomly on the game board
    and is consumed by the snake when it collides with it.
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
        self.rect: pygame.Rect = pygame.Rect(0, 0, segment_size, segment_size)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random position on the grid.
        
        The food position is chosen randomly within the bounds of the grid,
        ensuring it doesn't appear on top of the snake's current position.
        """
        # Generate random position within grid bounds
        x = random.randint(0, self.grid_width - 1)
        y = random.randint(0, self.grid_height - 1)
        
        # Convert grid position to pixel position
        self.position = (x * self.segment_size, y * self.segment_size)
        self.rect.x = self.position[0]
        self.rect.y = self.position[1]
    
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame.Rect representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        return self.rect
    
    def reset(self) -> None:
        """
        Reset the food to a new random position.
        
        This method generates a new food position, useful for restarting the game
        or when the food needs to be repositioned after being consumed.
        """
        self.generate_food()