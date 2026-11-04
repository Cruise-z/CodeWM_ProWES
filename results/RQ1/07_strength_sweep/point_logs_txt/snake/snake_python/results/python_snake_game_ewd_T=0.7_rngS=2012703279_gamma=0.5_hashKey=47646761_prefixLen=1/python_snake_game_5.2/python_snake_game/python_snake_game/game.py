"""
Game orchestration module for the snake game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the snake game lifecycle.
    
    This class manages the game state, including the snake, food, and
    collision detection. It handles the game loop and updates the game state.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = None
        self._food = None
        self._score = 0
        self._game_over = False
        self._initialize_game()
    
    def _initialize_game(self) -> None:
        """Initialize the game components."""
        # Initialize snake with a default position
        initial_snake_position = [(10, 7), (9, 7), (8, 7)]
        self._snake = Snake(initial_snake_position)
        
        # Initialize food
        self._food = Food(self._grid_width, self._grid_height)
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Game status message
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 20
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Set up clock for frame rate control
        clock = pygame.time.Clock()
        
        # Game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle key presses for snake direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Move snake
            self._snake.move(self._snake._direction)
            
            # Check for collisions
            if (Collision.check_wall_collision(self._snake, self._grid_width, self._grid_height) or
                Collision.check_self_collision(self._snake)):
                self._game_over = True
            
            # Check for food collision
            if Collision.check_food_collision(self._snake, self._food):
                # Increase score
                self._score += 1
                # Grow snake
                self._snake.grow()
                # Generate new food
                self._food.generate_food()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.segments:
                rect = pygame.Rect(
                    segment[0] * cell_size,
                    segment[1] * cell_size,
                    cell_size,
                    cell_size
                )
                pygame.draw.rect(screen, (0, 255, 0), rect)
            
            # Draw food
            food_rect = pygame.Rect(
                self._food.position[0] * cell_size,
                self._food.position[1] * cell_size,
                cell_size,
                cell_size
            )
            pygame.draw.rect(screen, (255, 0, 0), food_rect)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Quit pygame
        pygame.quit()
        
        # Return game status
        return "Game Over" if self._game_over else "Quit"
    
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score as integer.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over