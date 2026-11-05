"""
Snake entity module for the Snake Game.

This module implements the Snake class which handles the snake's movement,
growth, and position management within the game.
"""

import pygame
from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and can move in four directions:
    up, down, left, right. It grows when it eats food and can collide with itself.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20, 
                 initial_length: int = 3):
        """
        Initialize the Snake with its starting position and properties.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
            initial_length: The number of segments the snake starts with
        """
        self.segment_size = segment_size
        self.direction = (1, 0)  # Start moving to the right
        self.segments = []
        
        # Initialize snake body segments
        for i in range(initial_length):
            segment_x = initial_position[0] - i * segment_size
            segment_y = initial_position[1]
            self.segments.append((segment_x, segment_y))
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment to follow the previous segment,
        with the head moving according to the current direction.
        """
        # Calculate new head position
        head_x, head_y = self.segments[0]
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Shift all segments forward
        for i in range(len(self.segments) - 1, 0, -1):
            self.segments[i] = self.segments[i-1]
        
        # Update head position
        self.segments[0] = new_head
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added in the same position as the current tail segment.
        """
        tail = self.segments[-1]
        self.segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: The new direction as a tuple (dx, dy)
        """
        # Prevent 180-degree turns (can't go opposite direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self.segments[0]
    
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments.
        
        Returns:
            A list of tuples representing each segment's position
        """
        return self.segments[:]
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any part of its body,
            False otherwise
        """
        head = self.get_head()
        body = self.get_body()[1:]  # Exclude head from body check
        
        return head in body
    
    def set_position(self, position: Tuple[int, int]) -> None:
        """
        Set the position of the snake's head and adjust all segments accordingly.
        
        Args:
            position: The new position for the snake's head
        """
        head_x, head_y = position
        dx = head_x - self.segments[0][0]
        dy = head_y - self.segments[0][1]
        
        # Adjust all segments relative to the new head position
        for i, segment in enumerate(self.segments):
            self.segments[i] = (
                head_x - dx * i,
                head_y - dy * i
            )
    
    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position for the reset snake
        """
        self.direction = (1, 0)  # Reset direction to right
        self.segments = []
        
        # Reinitialize with initial length
        for i in range(3):
            segment_x = initial_position[0] - i * self.segment_size
            segment_y = initial_position[1]
            self.segments.append((segment_x, segment_y))