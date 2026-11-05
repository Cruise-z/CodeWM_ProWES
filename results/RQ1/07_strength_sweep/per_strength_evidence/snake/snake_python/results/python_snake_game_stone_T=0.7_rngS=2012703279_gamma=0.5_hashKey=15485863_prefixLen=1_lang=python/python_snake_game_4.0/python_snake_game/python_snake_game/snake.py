"""
Snake entity module for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of a list of body segments, with the first segment
    representing the head. The snake moves in discrete steps and can grow
    when it eats food.
    """
    
    def __init__(self, initial_position: Tuple[int, int], 
                 initial_direction: Tuple[int, int] = (1, 0)) -> None:
        """
        Initialize the Snake with an initial position and direction.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            initial_direction: The initial movement direction (dx, dy)
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = initial_direction
        self._grow_pending: bool = False
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self._body[0]
    
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all body segments.
        
        Returns:
            A list of (x, y) coordinates for each body segment
        """
        return self._body.copy()
    
    @property
    def direction(self) -> Tuple[int, int]:
        """
        Get the current movement direction of the snake.
        
        Returns:
            The direction vector (dx, dy)
        """
        return self._direction
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each body segment, with the head moving
        according to the current direction. If growth is pending, the tail
        segment is not removed.
        """
        if not self._body:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Insert new head at the beginning
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if not self._grow_pending:
            self._body.pop()
        else:
            # Reset growth flag
            self._grow_pending = False
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction vector (dx, dy)
            
        Note:
            The snake cannot reverse direction (e.g., from right to left).
        """
        # Prevent reversing direction
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Mark the snake to grow by one segment.
        
        The snake will add a new segment at the end of its body during the
        next move operation.
        """
        self._grow_pending = True
    
    def collides_with_self(self) -> bool:
        """
        Check if the snake's head collides with any part of its body.
        
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        if len(self._body) < 2:
            return False
            
        head = self.head
        # Check if head position matches any body segment (except the head itself)
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False