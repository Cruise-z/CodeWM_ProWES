"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the main game loop and manages game components.
    
    This class handles the initialization of game objects, processes user input,
    updates game state, checks for collisions, and renders the game display.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, grid_size: int = 10):
        """
        Initialize the game with specified screen dimensions and grid size.
        
        Args:
            screen_width: Width of the game screen in pixels.
            screen_height: Height of the game screen in pixels.
            grid_size: Size of the grid cells in pixels.
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_size = grid_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(screen_width, screen_height, grid_size)
        self._collision = Collision(screen_width, screen_height, grid_size)
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game clock for controlling frame rate
        self._clock = pygame.time.Clock()
        
        # Game state variables
        self._game_running = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles user input, updates game state, checks for collisions,
        and renders the game display.
        
        Returns:
            str: Status message indicating successful execution.
        """
        self._game_running = True
        
        while self._game_running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render_game()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        return "Game exited successfully"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to control snake direction.
        
        Args:
            key: The pressed key code.
        """
        # Prevent 180-degree turns
        current_direction = self._snake._direction
        
        if key == pygame.K_UP and current_direction != (0, 10):
            self._snake.change_direction((0, -10))
        elif key == pygame.K_DOWN and current_direction != (0, -10):
            self._snake.change_direction((0, 10))
        elif key == pygame.K_LEFT and current_direction != (10, 0):
            self._snake.change_direction((-10, 0))
        elif key == pygame.K_RIGHT and current_direction != (-10, 0):
            self._snake.change_direction((10, 0))
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_snake_boundary_collision(self._snake):
            self._game_running = False
        elif self._collision.check_snake_self_collision(self._snake):
            self._game_running = False
        elif self._collision.check_snake_food_collision(self._snake, self._food):
            # Snake ate food - grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _render_game(self) -> None:
        """
        Render the game display including snake, food, and score.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._grid_size, self._grid_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._grid_size, self._grid_size)
        )
        
        # Update display
        pygame.display.flip()