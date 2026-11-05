"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    @staticmethod
    def check_wall_collision(snake_head: Tuple[int, int], 
                           screen_width: int, 
                           screen_height: int, 
                           segment_size: int) -> bool:
        """
        Check if the snake head has collided with the game boundaries.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
            
        Returns:
            True if the snake head collides with the boundary, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    @staticmethod
    def check_food_collision(snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int], 
                           segment_size: int) -> bool:
        """
        Check if the snake head has collided with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food item
            segment_size: The size of each snake segment in pixels
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        head_x, head_y = snake_head
        food_x, food_y = food_position
        
        # Check if the snake head is at the same position as the food
        if (head_x == food_x and head_y == food_y):
            return True
            
        return False
    
    @staticmethod
    def check_self_collision(snake_segments: list) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: A list of (x, y) coordinates representing each snake segment
            
        Returns:
            True if the snake collides with itself, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        head = snake_segments[0]
        # Check if the head position matches any other segment
        for i, segment in enumerate(snake_segments):
            if i != 0 and segment == head:
                return True
                
        return False