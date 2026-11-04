"""
Game orchestration module for the Snake game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection.
"""

from typing import Tuple, Dict
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the Snake game lifecycle.
    
    This class manages the game state, including snake movement, food generation,
    and collision detection. It controls the main game loop and determines game outcomes.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the Game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells (default: 20)
            grid_height: Height of the game grid in cells (default: 20)
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._score = 0
        self._game_over = False
        
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            Status message indicating the result of the game execution.
        """
        # For this implementation, we'll simulate a single game step
        # In a full implementation, this would contain the main game loop
        try:
            # Perform a single game step
            self._update_game_state()
            
            # Check if game is over
            if self._game_over:
                return "game_over"
                
            return "success"
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for a single frame.
        
        This method handles snake movement, food generation, and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check all collisions
        collisions = Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        )
        
        # Handle collisions
        if collisions['snake_self_collision'] or collisions['boundary_collision']:
            self._game_over = True
            return
            
        # Check food consumption
        if collisions['food_consumption']:
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.segments)
    
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: New direction as (dx, dy) where:
                       (1, 0) = right, (-1, 0) = left,
                       (0, 1) = down, (0, -1) = up
        """
        self._snake.change_direction(direction)
    
    def get_game_state(self) -> Dict:
        """
        Get the current game state.
        
        Returns:
            Dictionary containing current game state information:
            - snake_segments: List of snake segment positions
            - food_position: Position of the food
            - score: Current score
            - game_over: Boolean indicating if game is over
        """
        return {
            'snake_segments': self._snake.segments,
            'food_position': self._food.position,
            'score': self._score,
            'game_over': self._game_over
        }