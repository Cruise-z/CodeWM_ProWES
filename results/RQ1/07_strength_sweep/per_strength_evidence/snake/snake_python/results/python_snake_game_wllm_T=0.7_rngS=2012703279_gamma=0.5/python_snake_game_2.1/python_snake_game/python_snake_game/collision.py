"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    Provides methods to check collisions between the snake and various game elements.
    """
    
    @staticmethod
    def check_collision_with_walls(snake_head: Tuple[int, int], 
                                   screen_width: int, 
                                   screen_height: int, 
                                   segment_size: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
            
        Returns:
            True if the snake head has collided with any boundary, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
        
    @staticmethod
    def check_collision_with_food(snake_head: Tuple[int, int], 
                                  food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake_head: The current position of the snake's head (x, y)
            food_position: The current position of the food (x, y)
            
        Returns:
            True if the snake head position matches the food position, False otherwise
        """
        return snake_head == food_position
        
    @staticmethod
    def check_collision_with_self(snake_segments: list) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: A list of (x, y) coordinates representing each snake segment
            
        Returns:
            True if the snake's head has collided with any of its body segments, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any body segment (excluding head itself)
        for segment in snake_segments[1:]:
            if segment == head:
                return True
        return False