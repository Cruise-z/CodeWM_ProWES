"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional
from .snake import Snake, Direction
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, including the snake, food, and
    collision detection, and controls the game loop execution.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells (default: 20).
            grid_height: Height of the game grid in cells (default: 15).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake([(grid_width // 2, grid_height // 2)])
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        self._score = 0
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        This method orchestrates the game execution, handling user input,
        updating game state, and checking for collisions.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # For this implementation, we'll simulate a simple game loop
        # In a real pygame implementation, this would handle events and rendering
        
        # Generate initial food position
        self._food.generate_food(self._snake.body)
        
        # Simulate a few moves for testing purposes
        for _ in range(5):
            if self._game_over:
                break
                
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            if self._collision.check_collision(self._snake, self._food):
                # Handle collision (game over or food eaten)
                if self._collision.check_wall_collision(self._snake) or \
                   self._collision.check_self_collision(self._snake):
                    self._game_over = True
                    break
                elif self._collision.check_food_collision(self._snake, self._food):
                    # Snake ate food
                    self._snake.grow()
                    self._score += 1
                    self._food.generate_food(self._snake.body)
        
        # Return game result
        if self._game_over:
            return "Game Over"
        return None
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Integer representing the current score.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            Boolean indicating whether the game has ended.
        """
        return self._game_over
    
    def change_snake_direction(self, direction: Direction) -> None:
        """
        Change the direction of the snake movement.
        
        Args:
            direction: The new direction to set for the snake.
        """
        self._snake.change_direction(direction)
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake = Snake([(self._grid_width // 2, self._grid_height // 2)])
        self._food = Food(self._grid_width, self._grid_height)
        self._game_over = False
        self._score = 0