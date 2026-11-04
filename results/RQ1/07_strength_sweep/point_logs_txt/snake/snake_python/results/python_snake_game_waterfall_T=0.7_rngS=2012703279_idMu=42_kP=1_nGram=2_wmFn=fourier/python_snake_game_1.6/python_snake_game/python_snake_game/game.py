"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 20, grid_height: int = 15,
                 segment_size: int = 20, fps: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of grid cells horizontally
            grid_height: Number of grid cells vertically
            segment_size: Size of each grid cell in pixels
            fps: Frames per second for the game loop
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        self.fps = fps
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(100, 100),
            initial_direction=(1, 0),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        self.collision = Collision(
            grid_width=grid_width,
            grid_height=grid_height,
            segment_size=segment_size
        )
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False
        self.score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(self.fps)
            
        return "lose"  # Default return if game ends normally
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self.snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self.snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self.snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self.snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if self.collision.check_boundary_collision(self.snake):
            self.running = False
            return
            
        if self.collision.check_self_collision(self.snake):
            self.running = False
            return
            
        # Check if snake ate food
        if self.collision.check_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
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
        
        # Update the display
        pygame.display.flip()