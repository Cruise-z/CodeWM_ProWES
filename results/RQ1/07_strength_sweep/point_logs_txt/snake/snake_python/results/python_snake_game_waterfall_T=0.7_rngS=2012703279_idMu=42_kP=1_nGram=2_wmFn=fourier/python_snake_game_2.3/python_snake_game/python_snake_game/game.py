"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the game lifecycle,
including handling user input, updating game state, and rendering the game.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: Size of each grid cell in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision()
        
        # Game state
        self.clock = pygame.time.Clock()
        self.running = False
        
    def handle_input(self) -> None:
        """
        Handle user input events for controlling the snake.
        
        Processes keyboard input to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update_game_state(self) -> None:
        """
        Update the game state for the current frame.
        
        Handles snake movement, food generation, and collision checking.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if self.collision.check_collision(
            self.snake, self.food, self.screen_width, self.screen_height
        ):
            # Check if snake ate the food
            if self.collision.check_food_collision(self.snake, self.food):
                # Grow the snake and generate new food
                self.snake.grow()
                self.food.generate_food()
            else:
                # Game over condition
                self.running = False
                
    def render_frame(self) -> None:
        """
        Render the current game frame to the screen.
        
        Draws the snake, food, and updates the display.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw game elements
        self.snake.draw(self.screen)
        self.food.draw(self.screen)
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game, handling input, updating state,
        and rendering frames until the game ends.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        self.running = True
        
        while self.running:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render frame
            self.render_frame()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Return appropriate status
        return "game_over"