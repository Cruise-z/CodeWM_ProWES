"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int], initial_length: int = 3) -> None:
        """
        Initialize the Snake with an initial position and length.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            initial_length: The initial length of the snake (default: 3)
        """
        self._body: List[Tuple[int, int]] = []
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        
        # Initialize the snake body
        x, y = initial_position
        for i in range(initial_length):
            self._body.append((x - i, y))
    
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.
        
        Returns:
            List of (x, y) tuples representing the snake's body segments
        """
        return self._body.copy()
    
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            The (x, y) position of the snake's head
        """
        return self._body[0]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body by removing the tail and adding a new head
        based on the current direction.
        """
        if not self._body:
            return
            
        # Calculate new head position
        head_x, head_y = self._body[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head and remove tail
        self._body.insert(0, new_head)
        self._body.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will extend by one segment in the direction of its tail.
        """
        if not self._body:
            return
            
        # Get the last segment (tail)
        tail_x, tail_y = self._body[-1]
        
        # Determine the direction of the tail segment relative to the second-to-last segment
        if len(self._body) > 1:
            prev_x, prev_y = self._body[-2]
            dx = tail_x - prev_x
            dy = tail_y - prev_y
        else:
            # If there's only one segment, we don't know the direction, so just add to the end
            dx, dy = 0, 0
            
        # Add a new segment at the tail position (extended by the direction)
        new_tail = (tail_x + dx, tail_y + dy)
        self._body.append(new_tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        if not self._body:
            return False
            
        head = self._body[0]
        # Check if head collides with any body segment except the head itself
        for segment in self._body[1:]:
            if head == segment:
                return True
        return False