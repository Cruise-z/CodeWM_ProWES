"""
Game orchestration module for the Python Snake Game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, collision detection, and game state.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the snake game lifecycle.
    
    This class manages the game state, including snake movement,
    food generation, collision detection, and game over conditions.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: The width of the game grid
            grid_height: The height of the game grid
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._score = 0
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game loop
        until the game is over. Handles events, updates game state,
        and renders the game.
        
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
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key presses to change snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render(screen, cell_size)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up pygame resources
        pygame.quit()
        
        return f"Game Over! Final Score: {self._score}"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_game_over(self._snake):
            self._game_over = True
            return
            
        # Check if snake ate food
        if self._collision.check_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Regenerate food at new position
            self._food.regenerate_food(self._snake.get_segments())
    
    def _render(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
            cell_size: Size of each grid cell in pixels
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            x, y = segment
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (x * cell_size, y * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        food_x, food_y = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (food_x * cell_size, food_y * cell_size, cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()