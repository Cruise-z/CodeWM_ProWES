"""
Snake entity implementation for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and can move in four directions:
    up, down, left, right. It grows when it eats food and can collide with itself.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: str = "RIGHT"
        self.grow_pending: bool = False
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and if grow_pending
        is True, a new segment is added at the tail. Otherwise, the tail segment
        is removed to maintain constant length.
        """
        if not self.segments:
            return
            
        # Get the current head position
        head_x, head_y = self.segments[0]
        
        # Calculate new head position based on direction
        if self.direction == "UP":
            new_head = (head_x, head_y - self.segment_size)
        elif self.direction == "DOWN":
            new_head = (head_x, head_y + self.segment_size)
        elif self.direction == "LEFT":
            new_head = (head_x - self.segment_size, head_y)
        elif self.direction == "RIGHT":
            new_head = (head_x + self.segment_size, head_y)
        else:
            # If direction is invalid, keep current head position
            new_head = (head_x, head_y)
            
        # Insert new head at the beginning of segments list
        self.segments.insert(0, new_head)
        
        # If grow_pending is True, don't remove the tail (snake grows)
        if self.grow_pending:
            self.grow_pending = False
        else:
            # Remove the last segment (tail) to maintain snake length
            self.segments.pop()
            
    def grow(self) -> None:
        """
        Mark the snake to grow by one segment in the next move.
        
        The actual growth happens during the next call to move().
        """
        self.grow_pending = True
        
    def change_direction(self, new_direction: str) -> None:
        """
        Change the direction of the snake, with validation to prevent 180-degree turns.
        
        Args:
            new_direction: The new direction to set ("UP", "DOWN", "LEFT", or "RIGHT")
        """
        # Prevent 180-degree turns (can't go opposite direction)
        if (new_direction == "UP" and self.direction != "DOWN") or \
           (new_direction == "DOWN" and self.direction != "UP") or \
           (new_direction == "LEFT" and self.direction != "RIGHT") or \
           (new_direction == "RIGHT" and self.direction != "LEFT"):
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        if not self.segments:
            return (0, 0)
        return self.segments[0]
        
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all the segments of the snake.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self.segments.copy()
        
    def is_colliding_with_self(self) -> bool:
        """
        Check if the snake's head has collided with any of its own segments.
        
        Returns:
            True if collision detected, False otherwise
        """
        if len(self.segments) < 2:
            return False
            
        head = self.get_head_position()
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(self.segments):
            if i == 0:  # Skip head
                continue
            if segment == head:
                return True
        return False
        
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake
        """
        self.segments = [initial_position]
        self.direction = "RIGHT"
        self.grow_pending = False