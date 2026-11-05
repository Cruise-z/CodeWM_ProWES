"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles various collision
checks between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_wall_collision(head_position: Tuple[int, int], 
                           screen_width: int, 
                           screen_height: int,
                           segment_size: int) -> bool:
        """
        Check if the snake's head has collided with the screen boundaries.
        
        Args:
            head_position: The current position of the snake's head (x, y)
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        x, y = head_position
        
        # Check if head is outside screen boundaries
        if x < 0 or x >= screen_width or y < 0 or y >= screen_height:
            return True
            
        return False
    
    @staticmethod
    def check_self_collision(segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            segments: List of current snake segment positions
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Check if head collides with any body segment
        head = segments[0]
        for segment in segments[1:]:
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
        # Create rectangles for both snake head and food
        head_rect = pygame.Rect(snake_head[0], snake_head[1], segment_size, segment_size)
        food_rect = pygame.Rect(food_position[0], food_position[1], segment_size, segment_size)
        
        # Check if rectangles intersect
        return head_rect.colliderect(food_rect)