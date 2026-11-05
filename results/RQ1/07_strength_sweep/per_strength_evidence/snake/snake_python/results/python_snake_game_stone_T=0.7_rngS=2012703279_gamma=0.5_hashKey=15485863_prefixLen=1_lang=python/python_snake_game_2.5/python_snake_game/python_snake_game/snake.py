"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of a list of body segments, each represented
    as a (x, y) coordinate tuple. The snake moves in discrete steps
    and grows when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake's head
            segment_size: The width and height of each snake segment
        """
        self._segment_size = segment_size
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self._body[0]
    
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment
        """
        return self._body.copy()
    
    @property
    def direction(self) -> Tuple[int, int]:
        """
        Get the current movement direction of the snake.
        
        Returns:
            A tuple (dx, dy) indicating the direction of movement
        """
        return self._direction
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and all other
        segments follow the previous segment's position.
        """
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Add new head position to beginning of body
        self._body.insert(0, new_head)
        
        # Remove tail segment (unless growing)
        self._body.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        # Get the position of the last segment
        tail = self._body[-1]
        
        # Add new segment at the same position as the tail
        self._body.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake's movement.
        
        Args:
            new_direction: A tuple (dx, dy) representing the new direction
            
        Note:
            The snake cannot reverse direction (e.g., from right to left).
        """
        # Prevent reversing direction
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def check_collision(self, other_positions: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head collides with any given positions.
        
        Args:
            other_positions: List of (x, y) positions to check collision against
            
        Returns:
            True if collision occurs, False otherwise
        """
        head = self.head
        return head in other_positions
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake collides with itself.
        
        Returns:
            True if the snake collides with itself, False otherwise
        """
        # Check if head collides with any body segment except the head itself
        head = self.head
        body_without_head = self._body[1:]
        return head in body_without_head