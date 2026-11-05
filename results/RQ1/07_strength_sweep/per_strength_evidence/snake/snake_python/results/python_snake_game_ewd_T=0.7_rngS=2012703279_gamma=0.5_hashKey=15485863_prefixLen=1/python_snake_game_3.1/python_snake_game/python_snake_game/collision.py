"""
Collision detection implementation for the Python Snake Game.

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
    def check_collision(snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int], 
                       segment_size: int = 20) -> bool:
        """
        Check if the snake head collides with the food.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            food_position: The position of the food (x, y)
            segment_size: The width and height of each grid segment
            
        Returns:
            True if the snake head and food positions overlap, False otherwise
        """
        # Simple rectangle collision check
        head_rect = pygame.Rect(snake_head[0], snake_head[1], segment_size, segment_size)
        food_rect = pygame.Rect(food_position[0], food_position[1], segment_size, segment_size)
        
        return head_rect.colliderect(food_rect)
        
    @staticmethod
    def check_boundary_collision(snake_head: Tuple[int, int], 
                                screen_width: int, 
                                screen_height: int, 
                                segment_size: int = 20) -> bool:
        """
        Check if the snake head collides with the screen boundaries.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each grid segment
            
        Returns:
            True if the snake head is outside the screen boundaries, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
                
    @staticmethod
    def check_self_collision(snake_segments: list, 
                           segment_size: int = 20) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_segments: List of (x, y) coordinates representing snake segments
            segment_size: The width and height of each grid segment
            
        Returns:
            True if the snake's head collides with any of its body segments, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        head = snake_segments[0]
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            segment_rect = pygame.Rect(segment[0], segment[1], segment_size, segment_size)
            head_rect = pygame.Rect(head[0], head[1], segment_size, segment_size)
            
            if head_rect.colliderect(segment_rect):
                return True
                
        return False