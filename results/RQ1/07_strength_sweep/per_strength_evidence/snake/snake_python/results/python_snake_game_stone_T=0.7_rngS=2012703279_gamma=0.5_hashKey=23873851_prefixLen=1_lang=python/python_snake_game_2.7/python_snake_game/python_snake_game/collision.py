"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    Provides methods to check if the snake has collided with itself,
    the boundaries, or has eaten the food.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: Current position of the snake's head
            
        Returns:
            bool: True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
            
        return False
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           body_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with its own body.
        
        Args:
            head_position: Current position of the snake's head
            body_segments: List of positions of the snake's body segments
            
        Returns:
            bool: True if collision with self occurred, False otherwise
        """
        # Check if head position matches any body segment
        return head_position in body_segments
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: Current position of the snake's head
            food_position: Current position of the food
            
        Returns:
            bool: True if collision with food occurred, False otherwise
        """
        return head_position == food_position