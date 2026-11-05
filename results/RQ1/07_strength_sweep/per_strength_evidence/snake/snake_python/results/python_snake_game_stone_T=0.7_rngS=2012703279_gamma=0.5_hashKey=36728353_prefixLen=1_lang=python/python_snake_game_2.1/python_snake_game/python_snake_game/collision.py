"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check for collisions between the snake,
    food, and game boundaries.
    """
    
    @staticmethod
    def check_collision_with_food(snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if the snake head and food positions match, False otherwise
        """
        return snake_head == food_position
    
    @staticmethod
    def check_collision_with_walls(snake_head: Tuple[int, int], 
                                   screen_size: Tuple[int, int], 
                                   segment_size: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            screen_size: The dimensions of the game screen (width, height)
            segment_size: The size of each snake segment in pixels
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        screen_width, screen_height = screen_size
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    @staticmethod
    def check_collision_with_self(snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of all snake segment positions (x, y)
            
        Returns:
            True if the snake head has collided with any body segment, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any body segment position
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False