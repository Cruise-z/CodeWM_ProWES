"""
Food generation implementation for the Snake Game.

This module defines the Food class which handles the generation and positioning
of food items that the snake can consume to grow.
"""

import pygame
import random
from typing import Tuple


class Food:
    """
    Represents a food item in the Snake Game.
    
    The food item appears at random positions on the game board and can be eaten
    by the snake to increase its size.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20, min_distance_from_edge: int = 40):
        """
        Initialize a new Food instance.
        
        Args:
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
            segment_size: The width and height of each snake segment.
            min_distance_from_edge: Minimum distance from screen edges where food can appear.
        """
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.min_distance_from_edge = min_distance_from_edge
        self.position = pygame.Rect(0, 0, segment_size, segment_size)
        self.generate_food()
    
    def generate_food(self) -> None:
        """
        Generate a new food item at a random valid position on the screen.
        
        The food will not appear too close to the screen edges or overlapping with 
        existing snake segments.
        """
        # Calculate valid boundaries considering minimum distance from edges
        left_bound = self.min_distance_from_edge
        right_bound = self.screen_width - self.min_distance_from_edge - self.segment_size
        top_bound = self.min_distance_from_edge
        bottom_bound = self.screen_height - self.min_distance_from_edge - self.segment_size
        
        # Ensure boundaries are valid
        if right_bound <= left_bound or bottom_bound <= top_bound:
            # If boundaries are invalid, use full screen
            left_bound = 0
            right_bound = self.screen_width - self.segment_size
            top_bound = 0
            bottom_bound = self.screen_height - self.segment_size
        
        # Generate random position within valid bounds
        x = random.randint(left_bound // self.segment_size, right_bound // self.segment_size) * self.segment_size
        y = random.randint(top_bound // self.segment_size, bottom_bound // self.segment_size) * self.segment_size
        
        self.position = pygame.Rect(x, y, self.segment_size, self.segment_size)
    
    def get_position(self) -> pygame.Rect:
        """
        Get the rectangle representing the food's position.
        
        Returns:
            A pygame.Rect object representing the food's position.
        """
        return self.position