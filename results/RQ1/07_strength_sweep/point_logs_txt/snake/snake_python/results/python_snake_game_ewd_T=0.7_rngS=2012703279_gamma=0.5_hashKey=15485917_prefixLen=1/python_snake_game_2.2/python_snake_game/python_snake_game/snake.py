"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int], 
                 initial_length: int = 3) -> None:
        """
        Initialize the Snake with a starting position and length.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            initial_length: The initial length of the snake (default: 3)
        """
        self._body: List[Tuple[int, int]] = []
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._growth_pending: int = 0
        
        # Initialize the snake body at the given position
        x, y = initial_position
        for i in range(initial_length):
            self._body.append((x - i, y))
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body positions by removing the tail and adding
        a new head position based on the current direction.
        """
        if not self._body:
            return
            
        # Get the current head position
        head_x, head_y = self._body[0]
        
        # Calculate new head position based on direction
        new_head = (head_x + self._direction[0], head_y + self._direction[1])
        
        # Add new head position
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._body.pop()
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (x, y) tuple
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def grow(self) -> None:
        """
        Grow the snake by one segment.
        
        The snake will grow by one segment the next time it moves.
        """
        self._growth_pending += 1
    
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.
        
        Returns:
            A list of (x, y) tuples representing the snake's body segments
        """
        return self._body.copy()
    
    def get_head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.
        
        Returns:
            A tuple (x, y) representing the snake's head position
        """
        if not self._body:
            return (0, 0)
        return self._body[0]
    
    def set_head(self, position: Tuple[int, int]) -> None:
        """
        Set the head position of the snake.
        
        This method is primarily used for resetting or initializing the snake.
        
        Args:
            position: The new head position (x, y)
        """
        if self._body:
            self._body[0] = position
        else:
            self._body.append(position)
    
    def get_length(self) -> int:
        """
        Get the current length of the snake.
        
        Returns:
            The number of segments in the snake's body
        """
        return len(self._body)
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any part of its body,
            False otherwise
        """
        if len(self._body) < 2:
            return False
            
        head = self._body[0]
        # Check if head collides with any body segment except the head itself
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False