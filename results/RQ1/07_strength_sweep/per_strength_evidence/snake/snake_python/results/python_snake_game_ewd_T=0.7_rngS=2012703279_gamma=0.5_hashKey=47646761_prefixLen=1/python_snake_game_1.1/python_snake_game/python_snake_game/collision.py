"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    food consumption, and boundary collisions.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> dict:
        """
        Check for all types of collisions in the game.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: List of all snake segment positions
            food_position: The current position of the food
            
        Returns:
            Dictionary containing collision status for different scenarios
        """
        # Check if snake hits itself
        self_collision = self._check_self_collision(snake_head, snake_segments)
        
        # Check if snake hits the boundary
        boundary_collision = self._check_boundary_collision(snake_head)
        
        # Check if snake eats food
        food_collision = self._check_food_collision(snake_head, food_position)
        
        return {
            "self_collision": self_collision,
            "boundary_collision": boundary_collision,
            "food_collision": food_collision
        }
    
    def _check_self_collision(self, head: Tuple[int, int], 
                            segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            head: Position of the snake's head
            segments: List of all snake segment positions
            
        Returns:
            True if head collides with body, False otherwise
        """
        # Skip checking the head against itself
        body_segments = segments[1:]
        
        # Check if head position matches any body segment
        return head in body_segments
    
    def _check_boundary_collision(self, head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with game boundaries.
        
        Args:
            head: Position of the snake's head
            
        Returns:
            True if head collides with boundary, False otherwise
        """
        head_x, head_y = head
        
        # Check if head goes beyond screen boundaries
        return (head_x < 0 or head_x >= self.screen_width or 
                head_y < 0 or head_y >= self.screen_height)
    
    def _check_food_collision(self, head: Tuple[int, int], 
                            food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with food.
        
        Args:
            head: Position of the snake's head
            food_position: Position of the food
            
        Returns:
            True if head collides with food, False otherwise
        """
        return head == food_position