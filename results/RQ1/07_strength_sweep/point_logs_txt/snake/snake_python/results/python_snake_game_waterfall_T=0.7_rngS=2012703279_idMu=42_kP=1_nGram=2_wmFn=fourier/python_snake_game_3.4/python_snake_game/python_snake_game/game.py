"""
Game orchestration module for the Snake Game.

This module implements the main game loop and handles the coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game lifecycle, including initialization,
    event handling, game updates, and rendering.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 800, grid_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in pixels
            grid_height: Height of the game grid in pixels
            segment_size: Size of each grid segment in pixels
        """
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Grid dimensions
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize Pygame components
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        initial_snake_pos = (grid_width // 2, grid_height // 2)
        self.snake = Snake(initial_snake_pos, segment_size)
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision()
        
        # Game state
        self.running = False
        self.score = 0
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the display.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        pygame.quit()
        
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self.snake.change_direction("UP")
        elif key == pygame.K_DOWN:
            self.snake.change_direction("DOWN")
        elif key == pygame.K_LEFT:
            self.snake.change_direction("LEFT")
        elif key == pygame.K_RIGHT:
            self.snake.change_direction("RIGHT")
            
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (Collision.check_wall_collision(self.snake, self.grid_width, self.grid_height) or
            Collision.check_self_collision(self.snake)):
            self.running = False
            return
            
        # Check if snake ate food
        if Collision.check_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 1
            
            # Generate new food position
            self.food.randomize_position()
            
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Update display
        pygame.display.flip()
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self.score
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        initial_snake_pos = (self.grid_width // 2, self.grid_height // 2)
        self.snake.reset(initial_snake_pos)
        self.food.randomize_position()
        self.score = 0