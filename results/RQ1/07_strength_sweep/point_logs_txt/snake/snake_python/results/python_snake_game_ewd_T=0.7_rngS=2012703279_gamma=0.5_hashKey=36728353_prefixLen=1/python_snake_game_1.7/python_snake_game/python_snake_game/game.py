"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between game entities like Snake, Food, and Collision detection.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game loop, input handling, and coordination
    between game entities.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game window dimensions
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Game grid dimensions
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = segment_size
        
        # Initialize game entities
        self._snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                             grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self._food = Food(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        self._collision = Collision(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        
        # Game state
        self._running = False
        self._clock = pygame.time.Clock()
        self._score = 0
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("quit" or "game_over")
        """
        self._running = True
        
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                    return "quit"
                
                if event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        return "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food):
            # Game over condition
            self._running = False
            return
            
        # Check if snake ate the food
        if self._collision.check_snake_food_collision(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 
                           self._segment_size, self._segment_size)
            )
        
        # Draw the food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], 
                       self._segment_size, self._segment_size)
        )
        
        # Update the display
        pygame.display.flip()
    
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score as integer
        """
        return self._score
        
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset(
            initial_position=(self._grid_width // 2 * self._segment_size,
                             self._grid_height // 2 * self._segment_size)
        )
        self._food.reset(self._grid_width, self._grid_height)
        self._score = 0
        self._running = False