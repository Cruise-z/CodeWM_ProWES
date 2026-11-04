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
    
    This class provides methods to check various types of collisions
    that occur during gameplay, such as snake-food collisions and
    snake-boundary collisions.
    """
    
    @staticmethod
    def check_collision(snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int], 
                       segment_size: int) -> bool:
        """
        Check if the snake head collides with the food.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            food_position: The position of the food (x, y)
            segment_size: The size of each grid segment in pixels
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        # Create rectangles for both snake head and food
        snake_rect = pygame.Rect(snake_head[0], snake_head[1], segment_size, segment_size)
        food_rect = pygame.Rect(food_position[0], food_position[1], segment_size, segment_size)
        
        # Check if rectangles intersect
        return snake_rect.colliderect(food_rect)
        
    @staticmethod
    def check_boundary_collision(snake_head: Tuple[int, int], 
                                screen_width: int, 
                                screen_height: int, 
                                segment_size: int) -> bool:
        """
        Check if the snake head collides with the game boundaries.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each grid segment in pixels
            
        Returns:
            True if the snake head collides with any boundary, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)
                
    @staticmethod
    def check_self_collision(snake_segments: List[Tuple[int, int]], 
                           segment_size: int) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake_segments: List of tuples representing snake segment positions
            segment_size: The size of each grid segment in pixels
            
        Returns:
            True if the snake collides with itself, False otherwise
        """
        if len(snake_segments) <= 1:
            return False
            
        # Get the head position
        head = snake_segments[0]
        
        # Create rectangle for head
        head_rect = pygame.Rect(head[0], head[1], segment_size, segment_size)
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            segment_rect = pygame.Rect(segment[0], segment[1], segment_size, segment_size)
            if head_rect.colliderect(segment_rect):
                return True
                
        return False