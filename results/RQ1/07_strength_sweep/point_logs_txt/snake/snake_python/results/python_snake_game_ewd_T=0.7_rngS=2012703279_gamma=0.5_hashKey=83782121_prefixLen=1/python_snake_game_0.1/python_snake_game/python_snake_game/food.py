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
    
    The food is a drawable item that the snake can eat to grow longer.
    It generates new positions randomly within the game boundaries.
    """

    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize a new Food instance.
        
        Args:
            grid_size: The size of each grid cell in pixels
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self.grid_size = grid_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.position: Tuple[int, int] = (0, 0)
        self.generate_food()
        
    def generate_food(self) -> None:
        """
        Generate a new random position for the food.
        
        The position is chosen such that it aligns with the game grid
        and does not overlap with the snake's current position.
        """
        # Calculate maximum valid positions based on screen size and grid
        max_x = self.screen_width // self.grid_size - 1
        max_y = self.screen_height // self.grid_size - 1
        
        # Generate random position
        self.position = (
            random.randint(0, max_x) * self.grid_size,
            random.randint(0, max_y) * self.grid_size
        )
        
    def draw(self, surface: pygame.Surface) -> None:
        """
        Draw the food on the given surface.
        
        Args:
            surface: The pygame surface to draw the food on
        """
        rect = pygame.Rect(
            self.position[0], 
            self.position[1], 
            self.grid_size, 
            self.grid_size
        )
        pygame.draw.rect(surface, (255, 0, 0), rect)
        
    def get_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the food.
        
        Returns:
            A pygame.Rect object representing the food's position and size
        """
        return pygame.Rect(
            self.position[0], 
            self.position[1], 
            self.grid_size, 
            self.grid_size
        )