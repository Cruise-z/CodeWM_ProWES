"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake and various game elements like food and boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check collisions between the snake,
    food, and game boundaries.
    """
    
    @staticmethod
    def check_wall_collision(snake_head: Tuple[int, int], 
                           screen_width: int, 
                           screen_height: int, 
                           segment_size: int) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    @staticmethod
    def check_self_collision(snake_segments: list) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Get the head position (first segment)
        head = snake_segments[0]
        
        # Check if head collides with any other segment
        for segment in snake_segments[1:]:
            if head == segment:
                return True
                
        return False
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int], 
                           segment_size: int) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            segment_size: The size of each snake segment in pixels
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        head_x, head_y = snake_head
        food_x, food_y = food_position
        
        # Simple rectangle-based collision detection
        # Check if snake head overlaps with food
        if (head_x == food_x and head_y == food_y):
            return True
            
        return False