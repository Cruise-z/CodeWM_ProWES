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
    
    def __init__(self, initial_position: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: str = "RIGHT"  # Initial direction
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the current direction.
        The head moves and the tail follows.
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
            # Invalid direction, keep current head position
            new_head = (head_x, head_y)
            
        # Add new head position
        self.segments.insert(0, new_head)
        
        # Remove the tail segment to maintain length (unless growing)
        # This will be handled in grow method when needed
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food. The last segment is duplicated
        to extend the snake's body.
        """
        if not self.segments:
            return
            
        # Duplicate the last segment to grow the snake
        tail = self.segments[-1]
        self.segments.append(tail)
        
    def change_direction(self, new_direction: str) -> None:
        """
        Change the snake's movement direction.
        
        Prevents 180-degree turns (e.g., from UP to DOWN or LEFT to RIGHT).
        
        Args:
            new_direction: The new direction to set ("UP", "DOWN", "LEFT", "RIGHT")
        """
        # Prevent 180-degree turns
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
        Get all snake segment positions.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self.segments.copy()
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any segment except the head
        """
        if len(self.segments) < 2:
            return False
            
        head = self.get_head_position()
        # Check if head collides with any segment except the first (which is the head)
        for i, segment in enumerate(self.segments):
            if i == 0:
                continue  # Skip head
            if segment == head:
                return True
        return False
        
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position for the snake
        """
        self.segments = [initial_position]
        self.direction = "RIGHT"