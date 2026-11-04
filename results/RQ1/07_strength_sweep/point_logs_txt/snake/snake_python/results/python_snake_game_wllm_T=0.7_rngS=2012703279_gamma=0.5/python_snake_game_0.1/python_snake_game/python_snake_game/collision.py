"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    food collisions, and boundary collisions.
    """

    def __init__(self, segment_size: int = 20, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            segment_size: The size of each snake segment in pixels
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self._segment_size = segment_size
        self._screen_width = screen_width
        self._screen_height = screen_height

    def check_collision(self, snake_head: Tuple[int, int], snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> dict:
        """
        Check for all types of collisions in the game.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: A list of all snake segments
            food_position: The current position of the food
            
        Returns:
            A dictionary containing boolean values for different collision types:
            - head_collision: True if snake head collides with body
            - food_collision: True if snake head collides with food
            - boundary_collision: True if snake head goes out of bounds
        """
        # Check if snake head collides with any body segment (excluding head itself)
        head_collision = snake_head in snake_segments[1:]
        
        # Check if snake head collides with food
        food_collision = snake_head == food_position
        
        # Check if snake head goes out of bounds
        boundary_collision = (
            snake_head[0] < 0 or 
            snake_head[0] >= self._screen_width or 
            snake_head[1] < 0 or 
            snake_head[1] >= self._screen_height
        )
        
        return {
            "head_collision": head_collision,
            "food_collision": food_collision,
            "boundary_collision": boundary_collision
        }

    def check_self_collision(self, snake_head: Tuple[int, int], snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with its own body.
        
        Args:
            snake_head: The current position of the snake's head
            snake_segments: A list of all snake segments
            
        Returns:
            True if the snake head collides with its body, False otherwise
        """
        return snake_head in snake_segments[1:]

    def check_food_collision(self, snake_head: Tuple[int, int], food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake_head: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        return snake_head == food_position

    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake's head goes out of game boundaries.
        
        Args:
            snake_head: The current position of the snake's head
            
        Returns:
            True if the snake head is out of bounds, False otherwise
        """
        return (
            snake_head[0] < 0 or 
            snake_head[0] >= self._screen_width or 
            snake_head[1] < 0 or 
            snake_head[1] >= self._screen_height
        )