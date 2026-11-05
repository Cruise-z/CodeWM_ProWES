"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-head with food, snake-head with boundaries, and
    snake-head with itself.
    """
    
    @staticmethod
    def check_collision(rect1: pygame.Rect, rect2: pygame.Rect) -> bool:
        """
        Check if two pygame.Rect objects collide with each other.
        
        Args:
            rect1: First rectangle to check
            rect2: Second rectangle to check
            
        Returns:
            True if rectangles intersect, False otherwise
        """
        return rect1.colliderect(rect2)
    
    @staticmethod
    def check_boundary_collision(head_rect: pygame.Rect, 
                                screen_width: int, 
                                screen_height: int) -> bool:
        """
        Check if the snake head has collided with game boundaries.
        
        Args:
            head_rect: Rectangle representing the snake head position
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            
        Returns:
            True if collision with boundary occurs, False otherwise
        """
        # Create boundary rectangles
        left_boundary = pygame.Rect(0, 0, 1, screen_height)
        right_boundary = pygame.Rect(screen_width - 1, 0, 1, screen_height)
        top_boundary = pygame.Rect(0, 0, screen_width, 1)
        bottom_boundary = pygame.Rect(0, screen_height - 1, screen_width, 1)
        
        # Check collision with any boundary
        return (head_rect.colliderect(left_boundary) or
                head_rect.colliderect(right_boundary) or
                head_rect.colliderect(top_boundary) or
                head_rect.colliderect(bottom_boundary))
    
    @staticmethod
    def check_self_collision(head_rect: pygame.Rect, 
                           segments: list) -> bool:
        """
        Check if the snake head has collided with any part of its body.
        
        Args:
            head_rect: Rectangle representing the snake head position
            segments: List of (x, y) tuples representing snake segments
            
        Returns:
            True if collision with self occurs, False otherwise
        """
        # Create a list of rectangles for all segments except the head
        segment_rects = []
        for segment in segments[1:]:  # Skip head segment
            segment_rects.append(pygame.Rect(segment[0], segment[1], 20, 20))
        
        # Check collision with any body segment
        for segment_rect in segment_rects:
            if head_rect.colliderect(segment_rect):
                return True
        return False