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
            
        # Calculate new head position based on current direction
        head_x, head_y = self._body[0]
        dx, dy = self._direction
        new_head = (head_x + dx, head_y + dy)
        
        # Add new head and remove tail
        self._body.insert(0, new_head)
        self._body.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will add a new segment in the same position as the current tail,
        effectively increasing its length by one.
        """
        if not self._body:
            return
            
        # Add a new segment at the tail position
        tail = self._body[-1]
        self._body.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        if not self._body:
            return False
            
        head = self._body[0]
        # Check if head collides with any body segment except the head itself
        for segment in self._body[1:]:
            if segment == head:
                return True
        return False