"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._score = 0
        self._game_over = False
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (grid_width * 20, grid_height * 20)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def _handle_events(self) -> None:
        """Handle pygame events including keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
    
    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checks."""
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        )
        
        # Check if game is over
        if Collision.check_game_over(collision_result):
            self._game_over = True
            return
            
        # Check if snake ate food
        if collision_result["food_collision"]:
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _draw_game(self) -> None:
        """Draw the current game state to the screen."""
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),
            pygame.Rect(
                self._food.position[0] * 20, 
                self._food.position[1] * 20, 
                20, 20
            )
        )
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Main game loop
        while not self._game_over:
            self._handle_events()
            self._update_game_state()
            self._draw_game()
            self._clock.tick(10)  # Control game speed
            
        # Clean up pygame
        pygame.quit()
        return "success"
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score.
        """
        return self._score
    
    def reset_game(self) -> None:
        """Reset the game to its initial state."""
        self._snake.reset()
        self._food.reset()
        self._score = 0
        self._game_over = False