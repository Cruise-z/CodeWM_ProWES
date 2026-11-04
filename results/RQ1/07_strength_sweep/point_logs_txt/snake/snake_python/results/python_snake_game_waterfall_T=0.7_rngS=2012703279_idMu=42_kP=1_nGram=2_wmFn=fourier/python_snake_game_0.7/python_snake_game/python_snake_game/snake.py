"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the boundaries.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Get the current head position
        head_x, head_y = self.segments[0]
        
        # Calculate new head position based on direction
        new_head_x = head_x + self.direction[0] * self.segment_size
        new_head_y = head_y + self.direction[1] * self.segment_size
        
        # Insert new head at the beginning of the segments list
        self.segments.insert(0, (new_head_x, new_head_y))
        
        # Remove the last segment (unless we're growing)
        # This is handled by the grow method when appropriate
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        # Add a new segment at the tail (last position)
        if len(self.segments) > 0:
            tail_x, tail_y = self.segments[-1]
            self.segments.append((tail_x, tail_y))
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
            
        Note:
            The snake cannot reverse direction directly (e.g., from right to left).
            This is a common rule in Snake games to prevent immediate self-collision.
        """
        # Prevent reversing direction directly
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self.segments[0]
    
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all positions of the snake segments.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self.segments.copy()
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        head = self.get_head_position()
        # Check if head position matches any body segment (excluding head itself)
        for segment in self.segments[1:]:
            if segment == head:
                return True
        return False
    
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake
        """
        self.segments = [initial_position]
        self.direction = (1, 0)  # Reset to moving right